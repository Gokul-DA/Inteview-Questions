package gokul.workingArea;

public class FInterfaceImplementation {


    public static void main(String[] args) {
//        FInterfaceImplementation fInterfaceImplementation = new FInterfaceImplementation();
//        System.out.println(fInterfaceImplementation.add(1,3));

//        FInterface fInterface = (a,b) -> a+a+b;
//        System.out.println(fInterface.add(1, 2));

//        ArrayList<Integer> arrayList1 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9));
//
//        arrayList1.stream()
//                .filter(n -> n % 2 == 0)
//                .forEach(System.out::println);

        String name = "Welcome";
        String name2 = "Welcome";
        String name1 = "Welcome".intern();

        System.out.println(name.equals(name1));
        System.out.println(name==(name2));
        System.out.println(name==name1);
//        StringBuffer a = new StringBuffer();
//        StringBuilder b = new StringBuilder();

    }
}
