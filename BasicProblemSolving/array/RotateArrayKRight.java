package BasicProblemSolving.array;

public class RotateArrayKRight {
    // Write a Java program to rotate an array to the right by k = 2 positions

    public static void main(String[] args) {
        int[] nums = {10, 20, 30, 40, 50};
        int k = 2;
        // o/p -> 40 50 10 20 30

        for(int j = 0 ; j < k; j++){
            int temp = nums[nums.length-1];
            for(int i = nums.length-1; i >= 1 ; i--){
                nums[i] = nums[i-1];
            }
            nums[0] = temp;
        }
        for(int num : nums){
            System.out.print(num + ",");
        }
    }
}
