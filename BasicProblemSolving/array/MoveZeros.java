package BasicProblemSolving.array;

public class MoveZeros {
    // Q71 – Move All Zeros to the End of an Array
    public static void main(String[] args) {
        int [] nums = {0, 10, 0, 20, 30, 0, 40};
        int index = 0;
        for(int i = 0; i < nums.length; i++){
           if(nums[i] != 0){
               nums[index] = nums[i];
               index++;
           }
        }
        for(int i = index; i < nums.length; i++){
            nums[i] = 0;
        }
        for(int num : nums){
            System.out.print(num + ",");
        }
    }
}
