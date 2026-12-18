package BasicProblemSolving.array;

public class MaxDiffArrayElements {
    // Write a Java program to find the maximum difference between two elements,
    // where the larger element must appear after the smaller element.
    public static void main(String[] args) {
        int[] nums = {2, 3, 10, 6, 4, 8, 1};
        int min = nums[0];
        int maxDiff = Integer.MIN_VALUE;

        for (int i = 1; i < nums.length; i++) {
            int difference = nums[i] - min;
            if (difference > maxDiff) maxDiff = difference;
            if (nums[i] < min) min = nums[i];
        }
        System.out.println("Maximum difference: " + maxDiff);
    }
}
