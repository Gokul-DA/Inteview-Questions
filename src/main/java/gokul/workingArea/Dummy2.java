package gokul.workingArea;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;


public class Dummy2 {
    public static void main(String[] args) {

        String s = "saiswetha";

        String reversed = Arrays.asList(s).stream()
                .map(a -> new StringBuilder(a).reverse().toString())
                .collect(Collectors.toList()).get(0);

        List<List<String>> a3 = new ArrayList<>();
        a3.add(Arrays.asList("ahtewsias"));
        a3.add(Arrays.asList("12","34"));

        System.out.println(a3.get(0));

        System.gc();

//        StringBuilder a1 = new StringBuilder(s);
//        method(a1.toString());
//        System.out.println("StringBuilder " + a1);

        ArrayList<Integer>  employees = new ArrayList<>();
        employees.stream().filter(emp->emp>1000).collect(Collectors.toList());
    }


    static void method(String a) {
        System.out.println("String " + a);
    }

    public int add(int a , int b){
        return a+b;
    }

    public static int add(int a , int b, int c, int d){
        return a+b+c+d;
    }


}
