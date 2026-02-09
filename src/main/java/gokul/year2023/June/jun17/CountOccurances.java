package gokul.year2023.June.jun17;

import java.nio.file.LinkPermission;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountOccurances {
    public static void main(String[] args) {
        String input = "Programming";
        String[] split = input.split("");
        HashMap<String, Integer> map = new HashMap<>();

        for (String a : split) {
            map.put(a, map.getOrDefault(a, 0) + 1);
        }

        for (Map.Entry<String, Integer> entry : map.entrySet())
            System.out.println(entry.getKey() + ":" + entry.getValue());

        newSol(input);
    }

    private static void newSol(String input){

        Map<String, Long> collect = Arrays.stream(input.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collect);
    }

}
