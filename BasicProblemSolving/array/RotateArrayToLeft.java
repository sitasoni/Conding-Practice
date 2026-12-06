package BasicProblemSolving.array;

public class RotateArrayToLeft {
    public static void main(String[] args) {
        int[] nums = {10, 20, 30, 40, 50};
        // output ->  20,30,40,50,10
        int temp = nums[0];

        for(int i = 0; i < nums.length-1;  i++){
            nums[i] = nums[i+1];
        }
        nums[nums.length-1] = temp;

        for(int num : nums){
            System.out.print(num + ",");
        }
    }
}
