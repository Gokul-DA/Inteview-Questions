package gokul.PractiseQuestions;

import java.util.Arrays;
import java.util.Collections;

public class SubsetSum {
    public static void main(String[] args) {
        // Subset sum in an array with sum k
        int[] input = {1, 5, 7, 2, 7, 9, 3, 6, 89, 2};
        Arrays.sort(input);
        subsetSum(input, 15);
//1,2,2,3,5,6,7,7,9,89
        //1,2,3,5,6,7,9,89
        input = new int[]{1, 5, 7, 2, 7, 9, 3, 6, 89, 2};
        subsetSumUnSorted(input, 6);
    }

    //assumed that we got sorted array
    private static void subsetSum(int[] input, int target) {

        if (input.length == 0)
            return;
        if (target <= 0)
            return;

        for(int first=0,last=input.length-1;first<=last;){
            if(input[first]+input[last]==target) {
                System.out.printf("%d and %d adds up to target %d\n", input[first], input[last], target);
                return;
            }
            if(input[first]+input[last]>target)
                --last;
            if(input[first]+input[last]<target)
                ++first;
        }

        System.out.println("No values can be add up to target");
    }


    //assumed that we got sorted array
    private static void subsetSumUnSorted(int[] input, int target) {

        if (input.length == 0)
            return;
        if (target <= 0)
            return;

        for(int first=0,last=input.length-1;first<=last;){
            if(input[first]+input[last]==target) {
                System.out.printf("%d and %d adds up to target %d\n", input[first], input[last], target);
                return;
            }
            if(input[first]+input[last]>target)
                --last;
            if(input[first]+input[last]<target)
                ++first;
        }

        System.out.println("No values can be add up to target");
    }
}
