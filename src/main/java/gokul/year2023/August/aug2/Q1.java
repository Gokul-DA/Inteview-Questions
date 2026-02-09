package gokul.year2023.August.aug2;

import java.util.ArrayList;
import java.util.Arrays;

public class Q1 {
    public static void main(String[] args) {
        //rotate the element in the array
        int[] a = {1,2,3,4  ,5};
        int r = 8;

//        System.out.println(rotateArray(r,a));
        System.out.println(Arrays.toString(rotateArray(a, r)));
    }

    private static ArrayList<Integer> rotateArray(int r, int[] a) {
        int actualR = r%a.length;
        ArrayList<Integer> arrayList = new ArrayList<>();
        for(int i: a)
            arrayList.add(i);
        for (int i = 0; i < actualR; i++) {
            int lastIndex =a.length-1;
            int lastElement = arrayList.remove(lastIndex);
            arrayList.add(0,lastElement);
        }
        return arrayList;
    }


    private static int[] rotateArray(int[] a, int r) {
        int n = a.length;
        if (n == 0) return new int[0];
        int actualR = r % n;
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = a[(i + actualR) % n];  // Right rotate formula
        }
        return result;
    }

//    a = 1,2,3,4,5,6
    // 3,4,5,1,2
    private static int[] leftRotate(int[]a,int r){
        if(a.length==0)
            return new int[0];
        int actualR = r%a.length;
        int[] result = new int[a.length];

        for(int i=a.length-1;i<=0;i--){
            result[i] = a[i];
        }
                return result;
    }
}
