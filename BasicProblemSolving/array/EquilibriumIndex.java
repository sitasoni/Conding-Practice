package BasicProblemSolving.array;

import javax.swing.text.html.StyleSheet;

public class EquilibriumIndex {
    // An equilibrium index is an index where the sum of all elements on its left side is equal to the sum of all elements on its right side.
    public static void main(String[] args) {
        int[] nums = {1, 3, 5, 2, 2};
        // Expected output: 2

        int leftSUm = 0;
        int totalSum = 0;
        int resultIndex = -1;

        for(int num : nums){
            totalSum += num;
        }

        for(int i = 0; i < nums.length; i++){
            int rightSum =  totalSum-leftSUm-nums[i];
            if(rightSum == leftSUm) {
                resultIndex = i;
                break;
            }
            else {
                leftSUm += nums[i];
            }
        }
        System.out.println("Result index : " + resultIndex);
    }
}
