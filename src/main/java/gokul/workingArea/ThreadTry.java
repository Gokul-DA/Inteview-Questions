package gokul.workingArea;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ThreadTry {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> System.out.println("Hello in AIC"));

        ArrayList<Integer> a = new ArrayList<>();
        List<Integer> collect = a.stream().filter(a1 -> { return a1 / 2 == 0;}).collect(Collectors.toList());
        t1.start();
        RunnableTry runnableTry = new RunnableTry();
        Thread t2 = new Thread(runnableTry);
        t2.start();
    }
}

class RunnableTry implements Runnable {

    @Override
    public void run() {
        System.out.println("Hello");
    }
}