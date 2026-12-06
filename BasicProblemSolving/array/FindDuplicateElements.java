package BasicProblemSolving.array;

import java.util.HashMap;

public class FindDuplicateElements {
    // Write a Java program to print all duplicate elements in an array.
    public static void main(String[] args) {
        int[] nums = {10, 20, 10, 30, 20, 40, 50};
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        }
        for(int num : map.keySet()){
            if(map.get(num) > 1) {
                System.out.println(num + " : " + map.get(num));
            }
        }
    }
}
