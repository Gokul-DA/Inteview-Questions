package gokul.PractiseQuestions;

import java.util.*;
import java.util.stream.Collectors;

public class DiffInOccurance {
    //Find least difference in occurrence of two nos. x and y in an array. Assume that these would occur at least once.
    public static void main(String[] args) {
        int[] input = {1, 2, 3, 5, 6, 9, 6, 7, 5, 3, 2, 1, 6, 9, 8, 4, 5};

        diffInOccurance(input, 1, 5);
    }

    private static void diffInOccurance(int[] input, int x, int y) {
        int minDiff = Integer.MAX_VALUE;
        int lastX=-1, lastY=-1;

        if(input.length<2)
            return;

        for(int i =0;i<input.length;i++){
            if(input[i]==x){
                lastX=i;
                if(lastY!=-1){
                    minDiff = Math.min(minDiff,Math.abs(lastX-lastY));
                }
            }
            if(input[i]==y){
                lastY=i;
                if(lastX!=-1){
                    minDiff = Math.min(minDiff,Math.abs(lastX-lastY));
                }
            }
        }

        System.out.println("Minimum Diff is "+minDiff);
    }


}
