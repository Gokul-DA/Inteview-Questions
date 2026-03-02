package gokul.workingArea;

import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;

public class StringImmutable {
    public static void main(String[] args) {
        String key = "abc";
        int value = 123;
        HashMap<String,Integer> map = new HashMap<>();
        map.put(key,value);

        key="xyz";
        key.charAt(0);
        System.out.println(map.get(key));

        StringBuilder a = new StringBuilder();
        a.append("1");
        a.append((String) null);
        System.out.println(a);

        ReentrantLock reentrantLock = new ReentrantLock(true);
    }
}
