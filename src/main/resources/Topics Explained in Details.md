
---
---
## Complete Spring Boot Request Lifecycle — End to End

Here's every stage a request passes through, from the moment it hits the server to when the response bytes leave. I'll use your app's actual components where applicable.

### 1. **Servlet Container Receives the Request**

The embedded **Tomcat** (default in Spring Boot) accepts the TCP connection, parses the raw HTTP bytes into an `HttpServletRequest` and `HttpServletResponse` object, and hands it to the **Servlet** pipeline.

### 2. **Servlet Filters (`FilterChain`)**

Before reaching any Spring code, the request passes through a chain of `jakarta.servlet.Filter` instances, executed in order. Each filter calls `filterChain.doFilter(request, response)` to pass control to the next one — or short-circuits the chain by writing directly to the response (e.g., returning 401).

**Your app's filter chain (in order of execution):**

| Order | Filter | What it does |
|-------|--------|-------------|
| 1 | **`CorsFilter`** | Handles CORS preflight (`OPTIONS`) and sets `Access-Control-*` headers. Configured in your [`CORSConfiguration.java`](/Users/gsudala1/AllProjectCodeBase/dsfm/fcsd-dsfm-internal/src/main/java/com/ford/dsfm/internal/security/CORSConfiguration.java) with `Ordered.HIGHEST_PRECEDENCE`. |
| 2 | **`DelegatingFilterProxy` → `springSecurityFilterChain`** | Spring Security's master filter — delegates to an internal chain of ~15 sub-filters (see next section). |
| 3 | **`UserContextFilter`** | Your custom [`OncePerRequestFilter`](/Users/gsudala1/AllProjectCodeBase/dsfm/fcsd-dsfm-internal/src/main/java/com/ford/dsfm/internal/security/UserContextFilter.java) that extracts the CDSID from the JWT and populates the request-scoped `UserContext` bean. Runs **after** Spring Security because it depends on `SecurityContextHolder` already having the `JwtAuthenticationToken`. |

> **Optional filters** you don't currently have but could exist: `OncePerRequestFilter` for request logging, `ContentCachingRequestWrapper` for request body caching, `CharacterEncodingFilter` (auto-configured by Spring Boot for UTF-8).

### 3. **Spring Security Filter Chain (inside `springSecurityFilterChain`)**

Your [`WebSecurityConfiguration.java`](/Users/gsudala1/AllProjectCodeBase/dsfm/fcsd-dsfm-internal/src/main/java/com/ford/dsfm/internal/security/WebSecurityConfiguration.java) defines **two `SecurityFilterChain` beans** with `@Order`:

**Order 10 — `resourceServerSecurityFilterChain`** (matches `/api/**`):

| Sub-filter | What it does |
|-----------|-------------|
| `SecurityContextHolderFilter` | Creates/cleans up the `SecurityContext` on the current thread |
| `HeaderWriterFilter` | Writes security headers (`X-Content-Type-Options`, `X-Frame-Options`, `Cache-Control`, etc.) |
| `CsrfFilter` | **Disabled** in your config via `csrf(AbstractHttpConfigurer::disable)` — skipped |
| `LogoutFilter` | Handles `/logout` — not relevant for API calls, passes through |
| `BearerTokenAuthenticationFilter` | **Key filter.** Extracts the `Authorization: Bearer <token>` header, calls your `JwtDecoder` (configured in [`CustomADDJwtDecoderConfiguration`](/Users/gsudala1/AllProjectCodeBase/dsfm/fcsd-dsfm-internal/src/main/java/com/ford/dsfm/internal/security/CustomADDJwtDecoderConfiguration.java)) to decode & validate the JWT (signature, expiry, issuer, audience), then creates a `JwtAuthenticationToken` and stores it in `SecurityContextHolder`. If no token or invalid token → calls `authenticationEntryPoint` (your `WebSecurityResponseExceptionHandler`) which returns **401**. |
| `JwtRolesConverter` | Applied inside `BearerTokenAuthenticationFilter` — converts JWT claims into `GrantedAuthority` objects (roles like `ROLE_xxx`) |
| `RequestCacheAwareFilter` | Restores saved requests after auth redirect — not relevant for stateless APIs |
| `SecurityContextHolderAwareRequestFilter` | Wraps the request to support `request.isUserInRole()`, `request.getUserPrincipal()` |
| `AnonymousAuthenticationFilter` | If no auth was set by previous filters, sets an anonymous token — but your config requires authentication so this gets rejected later |
| `SessionManagementFilter` | **`STATELESS`** policy in your config — no session is created or checked |
| `ExceptionTranslationFilter` | Catches `AccessDeniedException` / `AuthenticationException` from downstream and delegates to your `exceptionHandler` (`accessDeniedHandler` → 403, `authenticationEntryPoint` → 401) |
| `AuthorizationFilter` | **Evaluates your `authorizeHttpRequests` rules.** For `/api/**`: checks `anyRequest().authenticated()`. If the user is not authenticated → throws `AccessDeniedException` → 401/403. **This is where**, as I identified earlier, **there's no screen-level authorization** — it only checks "is there a valid JWT?", not "does this user have access to screenCode X?" |

**Order 30 — `httpSecurityFilterChain`** (matches everything else):
- Permits public paths (`/swagger-ui/**`, `/health/**`, `/v3/api-docs/**`, etc.)
- Requires authentication for everything else via HTTP Basic

> ⚠️ **Note:** Your Order 30 chain has `antMatcher("/api/**").permitAll()` which is redundant/conflicting with Order 10. Since Order 10 matches `/api/**` first, Order 30's `/api/**` rule is never reached.

### 4. **`DispatcherServlet`**

After all filters pass, the request reaches Spring MVC's central `DispatcherServlet`. It orchestrates everything from here:

#### 4a. **`HandlerMapping` — Find the Controller Method**

`RequestMappingHandlerMapping` matches the HTTP method + URL path to a `@RequestMapping`/`@GetMapping`/etc. annotated method.

Example: `GET /api/v1/file-operation/manage-file/listallfiles` → `ManageFileController.getAllFiles()`

If no handler found → **404 Not Found**.

> **Optional:** `HandlerInterceptor` beans (`preHandle`, `postHandle`, `afterCompletion`) execute here if registered. You don't currently have custom interceptors, but **this is where a screen-access interceptor would go**.

#### 4b. **`HandlerInterceptor.preHandle()`** *(optional — you have none currently)*

Interceptors registered via `WebMvcConfigurer.addInterceptors()` run here **before** the controller. They can short-circuit by returning `false`. This is the ideal hook for the screen-access check I recommended.

#### 4c. **`HandlerAdapter` — Prepare to Invoke the Method**

`RequestMappingHandlerAdapter` takes over. Before calling your method, it resolves all method arguments:

### 5. **Argument Resolution**

Each `@RequestParam`, `@PathVariable`, `@RequestBody`, etc. is resolved by a specific `HandlerMethodArgumentResolver`:

| Annotation | Resolver | Example in your code |
|-----------|----------|---------------------|
| `@RequestParam` | `RequestParamMethodArgumentResolver` | `String screenCode`, `String mode`, `String fileType` |
| `@PathVariable` | `PathVariableMethodArgumentResolver` | Used in `AuditHistoryController` |
| `@RequestBody` | `RequestResponseBodyMethodProcessor` (uses `HttpMessageConverter` / Jackson) | Used in signed-URL upload |
| `@RequestPart` / `MultipartFile` | `RequestPartMethodArgumentResolver` | Used in upload controllers |
| `HttpServletRequest` | `ServletRequestMethodArgumentResolver` | `downloadFilexml(HttpServletRequest req)` |
| Spring beans like `UserContext` | **Not resolved here** — injected via constructor DI at bean creation time | `userContext` field |

> **Optional resolvers:** `@RequestHeader`, `@CookieValue`, `@ModelAttribute`, `@SessionAttribute`, `Principal`, `Authentication` — all have dedicated resolvers.

### 6. **Bean Validation (`@Validated`)**

Your controller is annotated with `@Validated`, so **after** arguments are resolved, the `MethodValidationInterceptor` (an AOP-based post-processor) kicks in and validates each parameter's constraints:

```java
@RequestParam @NotEmpty @Pattern(regexp = REGEX_NUMBERS_ONLY) @Size(min = 1, max = SCREEN_CODE_SIZE) String screenCode
```

If validation fails → throws `ConstraintViolationException` → handled by Spring's exception handling → **400 Bad Request** with error details.

> For `@RequestBody` objects, validation uses `@Valid` and triggers the `Validator` on the deserialized object. For `@RequestParam`/`@PathVariable`, it uses method-level validation via the `@Validated` class annotation.

### 7. **Controller Method Execution**

Now your actual business code runs. Taking `getAllFiles()` as an example:

```java
public ListAllFilesResponse getAllFiles(..., String screenCode) {
    String userId = userContext.getCdsId();  // ← reads from request-scoped bean (populated by UserContextFilter)
    // ... calls manageFileService.getAllFiles(...)
}
```

**What happens inside:**
1. `userContext.getCdsId()` — accesses the `@RequestScope` proxy, which delegates to the actual `UserContext` instance stored in the current request's attributes
2. `manageFileService.getAllFiles(...)` — calls the `@Service`, which calls `@Repository` (JPA), which calls the database
3. The result is built into a response DTO (`ListAllFilesResponse`)

> **Optional:** `@Transactional` on the service method wraps the DB calls in a transaction (your `ManageFileService` uses it on some methods). Spring creates a proxy that begins/commits/rolls back the transaction around the method.

### 8. **Return Value Handling**

The `HandlerMethodReturnValueHandler` processes the returned object:

| Return type | Handler | What it does |
|------------|---------|-------------|
| POJO (e.g., `ListAllFilesResponse`) | `RequestResponseBodyMethodProcessor` | Serializes via Jackson `ObjectMapper` to JSON (because of `produces = APPLICATION_JSON_VALUE`) |
| `ResponseEntity<Resource>` | `HttpEntityMethodProcessor` | Sets status code, headers (Content-Type, Content-Disposition), and streams the body |
| `void` | `VoidMethodReturnValueHandler` | Just completes with whatever status is already set |

**Content Negotiation:** Spring checks the `Accept` header against the `produces` value. If they don't match → **406 Not Acceptable**.

**`HttpMessageConverter` selection:** Based on the media type, Spring picks the right converter:
- `application/json` → `MappingJackson2HttpMessageConverter`
- `application/vnd.ms-excel` → writes the `Resource` bytes directly
- `application/xml` → `MappingJackson2XmlHttpMessageConverter` or JAXB

### 9. **`HandlerInterceptor.postHandle()`** *(optional — you have none)*

Runs after the controller returns but **before** the response is written. Can modify the `ModelAndView` (not relevant for REST APIs).

### 10. **Exception Handling (if anything failed in steps 5–8)**

If an exception was thrown at any point, Spring's exception resolution kicks in:

| Exception | Handler | Result |
|----------|---------|--------|
| `ConstraintViolationException` | `DefaultHandlerExceptionResolver` or `@ExceptionHandler` | **400** |
| `BaseBodyResponseException` | Likely a `@ControllerAdvice` / `@ExceptionHandler` in your Ford base library | Custom error response (400, 404, 500, etc.) |
| `AccessDeniedException` | `ExceptionTranslationFilter` (Spring Security) | **403** |
| `HttpMessageNotReadableException` | `DefaultHandlerExceptionResolver` | **400** |
| `NoHandlerFoundException` | Default | **404** |
| `HttpRequestMethodNotSupportedException` | Default | **405** |
| Any unhandled exception | Spring Boot's `BasicErrorController` | **500** with error JSON |

> **Optional:** `@ControllerAdvice` classes can define global `@ExceptionHandler` methods. The Ford `cloudnative-base` library likely provides one.

### 11. **Response Filters (outgoing)**

The response flows back **up** through the same filter chain in reverse order:

- `UserContextFilter.doFilterInternal()` — returns (nothing to do on the way out)
- **Spring Security filters** — `ExceptionTranslationFilter` may add security headers
- **`HeaderWriterFilter`** — adds `X-Content-Type-Options: nosniff`, `X-Frame-Options: DENY`, etc.
- **`CorsFilter`** — adds `Access-Control-Allow-Origin`, `Access-Control-Allow-Methods` headers

### 12. **`HandlerInterceptor.afterCompletion()`** *(optional — you have none)*

Runs after the response is fully written, even if an exception occurred. Used for cleanup/logging.

### 13. **Tomcat Writes the Response**

Tomcat serializes the `HttpServletResponse` back to raw HTTP bytes and sends them over the TCP connection. Connection is kept alive or closed based on `Connection` header / HTTP version.

### Visual Summary for Your App

```
Client (Browser/Postman)
  │
  ▼
Tomcat (parse HTTP → HttpServletRequest)
  │
  ▼
CorsFilter ──── CORS preflight? → 200 OK (short-circuit)
  │
  ▼
Spring Security FilterChain (Order 10 for /api/**)
  ├── BearerTokenAuthenticationFilter
  │     ├── No token? → 401 (short-circuit)
  │     ├── Invalid/expired? → 401 (short-circuit)
  │     └── Valid → JwtAuthenticationToken in SecurityContext
  ├── AuthorizationFilter
  │     └── authenticated()? → pass / 403 (short-circuit)
  │                            ⚠️ NO screen-level check here
  │
  ▼
UserContextFilter → extract CDSID from JWT → UserContext.setCdsId()
  │
  ▼
DispatcherServlet
  ├── HandlerMapping → find controller method
  ├── (no interceptors)
  ├── Argument Resolution (@RequestParam, etc.)
  ├── Bean Validation (@Validated constraints)
  │     └── fails? → 400
  ├── Controller method executes
  │     ├── userContext.getCdsId()
  │     ├── service → repository → DB
  │     └── ⚠️ NO check: "does this user have access to this screenCode?"
  ├── Return value → Jackson → JSON bytes
  │
  ▼
Response filters (reverse order)
  │
  ▼
Tomcat writes HTTP response bytes
  │
  ▼
Client receives response
```


---
---
