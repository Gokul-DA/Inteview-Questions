package gokul.year2026.feb;

public static void main(String[] args) {
    //What will be the output of this program.
    A a = new C();
    a.method1();
    a.method2();
}

static class Synchronized {
    public static void main(String[] args) {
        //Questions 1
        /*
            Synchronized obj = new Synchronized();
            Thread t1 = new Thread(() -> obj.method1());
            Thread t2 = new Thread(() -> obj.method2());
        */

        //Question 2:
        /*
            Synchronized obj1 = new Synchronized();
            Synchronized obj2 = new Synchronized();

            Thread t1 = new Thread(() -> obj1.method1());
            Thread t2 = new Thread(() -> obj2.method1());
          */


    }

    public synchronized void method1() {
        System.out.println("me1");
    }

    public synchronized void method2() {
        System.out.println("me2");
    }
}

public class Q1 {


    //What will happen if 10 threads call this method at same time.
    public static String append(String a) {
        StringBuilder a1 = new StringBuilder();
        a1.append(a);
        a1.append("123");
        return a1.toString();
    }
}

class A {
    public static void method1() {
        System.out.println("Static A");
    }

    public void method2() {
        System.out.println("A ");
    }
}

class B extends A {
    public static void method1() {
        System.out.println("Static B");
    }

    public void method2() {
        System.out.println("B ");
    }
}

class C extends B {
    public static void method1() {
        System.out.println("Static C");
    }

    public void method2() {
        System.out.println("C ");
    }
}