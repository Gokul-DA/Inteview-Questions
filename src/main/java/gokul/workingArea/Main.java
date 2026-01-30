package gokul.workingArea;

class Parent {
    void display() {
        System.out.println("Parent's display method");
    }
}

class Child extends Parent {
    void display() {
        System.out.println("Child's display method");
    }
}

public class Main {
    public static void main(String[] args) {
        Parent obj = new Child(); // Reference of Parent, Object of Child
        obj.display(); // Calls Parent's display method (static binding)
    }
}
