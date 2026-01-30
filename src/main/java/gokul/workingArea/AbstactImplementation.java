package gokul.workingArea;

public class AbstactImplementation extends AbstractClass {

    AbstactImplementation(int age, String name) {
        super(age,name);
    }

    public static void main(String[] args) {
        AbstactImplementation abstactImplementation = new AbstactImplementation(2,"Gokul");
        System.out.println(abstactImplementation.getName());
        abstactImplementation.dummy();
    }

    void dummy(){
        System.out.println(super.age);
    }
}
