package gokul.year2025.Dec2025;

import java.util.Arrays;
import java.util.Collections;

public class MaxArray {

    public static void main(String[] args) {

        int i = secondHighestSalary(new int[]{25000, 30000, 45000, 25000, 60000});
        System.out.println(i);
    }

    public static int secondHighestSalary(int[] salaries) {
        if (salaries == null || salaries.length < 2) {
            return -1;
        }

        Integer highest = null;
        Integer secondHighest = null;

        for (int salary : salaries) {
            // Skip if salary already equals highest or second highest
            if (highest != null && salary == highest) continue;
            if (secondHighest != null && salary == secondHighest) continue;

            if (highest == null || salary > highest) {
                secondHighest = highest;
                highest = salary;
            } else if (secondHighest == null || (salary > secondHighest && salary < highest)) {
                secondHighest = salary;
            }
        }

        return secondHighest == null ? -1 : secondHighest;
    }


    public static int secondHighestSalary1(int[] salaries) {
        return Arrays.stream(salaries)
                .distinct()        // remove duplicates
                .boxed()
                .sorted(Collections.reverseOrder())  // sort descending
                .skip(1)           // skip the highest
                .findFirst()
                .orElse(-1);       // no second highest
    }


    public static int secondSalary2(int[] salaries){
        if (salaries == null || salaries.length < 2) return -1;

        int firstMax = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

//     /*
//     for each salary:
//    if salary > firstMax:
//        secondMax = firstMax
//        firstMax = salary
//    else if salary > secondMax AND salary != firstMax:
//        secondMax = salary*/

        // Your logic here (3-5 lines)
        for( int s: salaries){
            if(s>firstMax){
                secondMax=firstMax;
                firstMax=s;
            } else if (s>secondMax&& s!=firstMax) {
                secondMax=s;
            }
        }


        return secondMax == Integer.MIN_VALUE ? -1 : secondMax;
    }
}
