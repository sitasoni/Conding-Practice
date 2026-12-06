package BasicProblemSolving.array;

import java.util.HashSet;

public class RemoveDuplicateElement {
    // Q69 : Write a Java program to remove duplicate elements and print only unique elements.
    public static void main(String[] args) {
        int[] nums = {10, 20, 10, 30, 20, 40, 50};
        HashSet<Integer> set = new HashSet<>();

        for(int num : nums){
           set.add(num);
        }
        for(int num : set){
            System.out.print(num + " ");
        }
    }
}
