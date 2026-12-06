package BasicProblemSolving.array;

import java.util.HashSet;

public class FindCommonElements {
    // Q70 – Find Common Elements Between Two Arrays
    public static void main(String[] args) {
        int[] arr1 = {10, 20, 30, 40, 50};
        int[] arr2 = {30, 40, 50, 60, 70};
        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < arr1.length; i++) {
            for (int j : arr2) {
                if (arr1[i] == j) {
                    set.add(j);
                }
            }
        }
        for (int num : set) {
            System.out.print(num + " ");
        }
    }
}
