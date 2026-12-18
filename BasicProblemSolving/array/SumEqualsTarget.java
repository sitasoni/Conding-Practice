package BasicProblemSolving.array;

public class SumEqualsTarget {
    // Given an array and a target value, find two elements whose sum equals the target.

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        int[] result = new int[2];
        boolean isFound = false;

        for(int i = 0; i < nums.length && !isFound; i++){
            for(int j = i+1; j < nums.length; j++){
                if(nums[i] + nums[j] == target){
                    isFound = true;
                    result[0] = nums[i];
                    result[1] = nums[j];
                    break;
                }
            }
        }
        if(!isFound)System.out.println("No such numbers are found");
        else  System.out.println("Numbers : " + result[0] + " and " + result[1]);
    }
}
