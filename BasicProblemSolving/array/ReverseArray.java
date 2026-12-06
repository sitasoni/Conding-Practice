package BasicProblemSolving.array;

public class ReverseArray {
    // Write a Java program to reverse an integer array without using another array.
    public static void main(String[] args) {
        int [] nums = {10, 20, 30, 40, 50};

        for(int i = 0; i < nums.length/2; i++){
            int num = nums[i];
            nums[i] = nums[nums.length-1-i];
            nums[nums.length-1-i] = num;
        }
        for(int num : nums){
            System.out.print(num + " ");
        }
    }
}
