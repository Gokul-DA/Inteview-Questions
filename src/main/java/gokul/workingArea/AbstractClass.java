package gokul.workingArea;

public abstract class AbstractClass {
    int age;
    String name;
    AbstractClass(int age, String name){
        this.age = age;
        this.name = name;
    }

    int getAge(){
        return this.age;
    }

    String getName(){
        System.out.println("insdie name");
        return this.name;
    }

}
