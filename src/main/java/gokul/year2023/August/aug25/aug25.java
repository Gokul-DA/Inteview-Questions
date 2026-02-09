package gokul.year2023.August.aug25;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class aug25 {
    public static void main(String[] args) {

        List<Integer> listOfIntegers = Arrays.asList(1, 2, 3, 4, 56, 7, 89, 10);
        Comparator<Integer> comparator = (a,b) -> b-a;
        Optional<Integer> max = listOfIntegers.stream().max(Integer::compareTo);
        Optional<Integer> min = listOfIntegers.stream().min(Integer::compareTo);
        System.out.println(max);
        System.out.println(min);
    }

    private static void newSol(List<Integer> listOfIntegers){
        IntSummaryStatistics collect = listOfIntegers.stream().collect(Collectors.summarizingInt(t->t));
        System.out.println(collect.getMax());
        System.out.println(collect.getMin());
    }
}
