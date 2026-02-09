package gokul.year2023.August.aug3;

import java.util.HashMap;
import java.util.HashSet;

//Incedo
public class Q2 extends Student {

    public Q2(int id) {
        super(id);
    }

    public static void main(String[] args) {
        //array sum = 5
        int[] ints = new int[]{2, 4, 3, 5, 1,5};
        int sum = 5;
        //{2,3},{4,1},{5};

//        findSum(ints, sum);
        finSumUsingSet(ints,sum);
//        Student student = new Student(1);

    }

    private static void findSum(int[] ints, int sum) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int a : ints) {
            if (sum == a) {
                System.out.println(sum);
                continue;
            }
            int complement = sum - a;
            if (map.containsKey(complement)) {
                System.out.println(a + " " + map.get(complement));
            } else
                map.put(a, a);
        }
    }
//2, 4, 3, 5, 1,5
    private static void finSumUsingSet(int[] a,int sum){
        HashSet<Integer> integerHashSet = new HashSet<>();
        if(a.length<2)
            return;
        for(int b: a){
            if(b==sum) {
                System.out.println(b);
                continue;
            }
            int complement = sum-b;
            if(integerHashSet.contains(complement))
                System.out.println(b+" "+complement);
            else
                integerHashSet.add(b);
        }
    }
}
