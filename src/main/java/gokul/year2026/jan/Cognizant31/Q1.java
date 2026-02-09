package gokul.year2026.jan.Cognizant31;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Q1 {
    public static void main(String[] args) {
        String string = "Java Programming";

        LinkedHashMap<String, Long> collect = Arrays.stream(string.split(""))
                .collect(
                        Collectors.collectingAndThen(
                                Collectors.groupingBy(
                                        Function.identity(),
                                        Collectors.counting()
                                ), map -> map.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                                        .collect(
                                                Collectors.toMap(
                                                        Map.Entry::getKey,
                                                        Map.Entry::getValue,
                                                        (oldvalue, newValue) -> oldvalue,
                                                        LinkedHashMap::new
                                                )
                                        )
                        )
                );
    }
}
