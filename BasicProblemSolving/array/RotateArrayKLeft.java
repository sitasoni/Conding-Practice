package BasicProblemSolving.array;

public class RotateArrayKLeft {
    // Write a Java program to rotate an array to the left by 2 positions.
    // Interview -> For large values of k, you can reduce unnecessary rotations using:

    public static void main(String[] args) {
        int[] nums = {10, 20, 30, 40, 50};
        int k = 2;
        // output -> 30 40 50 10 20

        for(int j = 0; j < k; j++){
            int temp = nums[0];
            for(int i = 0; i < nums.length-1; i++){
                nums[i] = nums[i+1];
            }
            nums[nums.length-1] = temp;
        }
        for(int num : nums){
            System.out.print(num + ",");
        }
    }
}
