package gokul.workingArea;

import java.util.ArrayList;
import java.util.Optional;
import java.util.function.Predicate;

public class Animal {
    String name;

    public void makeSound(){
        System.out.println("Make sound");
    }

}

class Dog extends Animal implements Animal2,Animal1{
    public     void makeSound(){
        System.out.println("bark");
    }

    @Override
    public void a1() {
        Animal2.super.a1();
    }
}


class MainClass{
    public static void main(String[] args) {
        Dog d = new Dog();
        d.a1();
        Optional.of(null);
    }
}

interface Animal1{
    private void a() {

    }

    default void a1(){
        System.out.println("a1 in 1");
    }

    static void a2() {

    }
}

interface Animal2{
    private void a() {

    }

    default void a1(){
        System.out.println("a1 in 2");

    }

    static void a2() {

    }
}