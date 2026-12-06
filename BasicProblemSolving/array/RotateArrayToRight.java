package BasicProblemSolving.array;

public class RotateArrayToRight {
    public static void main(String[] args) {
        int[] nums = {10, 20, 30, 40, 50};
        // output -> 50 10 20 30 40

        int temp = nums[nums.length-1];
        for(int i = nums.length-1; i >= 1 ; i--){
            nums[i] = nums[i-1];
        }
        nums[0] = temp;
        for(int num : nums){
            System.out.print(num + ", ");
        }
    }
}
