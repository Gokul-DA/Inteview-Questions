package gokul.year2023.August.aug3;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Q1 {
//    FSS
    public static void main(String[] args) {
        String nameAndSkill= "GokulSJavaCamunda";


        countOccurrences(nameAndSkill);
//        countOccurrencesUsingMap(nameAndSkill);
//        countOccurencesUsingStream(nameAndSkill);

    }

    private static void countOccurrences(String input){
        String str = "GokulSJavaCamunda";
        int[] freq = new int[256];  // ASCII range

        for (char c : str.toCharArray()) {
            freq[c]++;
        }

        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > 0) {
                System.out.println((char)i + ": " + freq[i]);
            }
        }
    }

    private static void countOccurrencesUsingMap(String input){
        HashMap<String,Integer> hashMap =new HashMap<>();
        for(String a : input.split(""))
            hashMap.put(a, hashMap.getOrDefault(a,0)+1);
        for(Map.Entry<String,Integer> entry : hashMap.entrySet())
            System.out.println(entry.getKey()+" "+entry.getValue());
    }

    private static void countOccurencesUsingStream(String input){
        Map<String, Long> collect = Arrays.stream(input.split("")).collect(Collectors.groupingBy(t->t, Collectors.counting()));
        for(Map.Entry<String,Long> entry : collect.entrySet())
            System.out.println(entry.getKey()+" "+entry.getValue());
    }
}
