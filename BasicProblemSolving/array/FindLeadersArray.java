package BasicProblemSolving.array;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class FindLeadersArray {
    // An element is called a leader if it is greater than or equal to every element on its right side.
    public static void main(String[] args) {
        int[] nums = {16, 17, 4, 3, 5, 2};
        // output -> 17, 5, 2

        int maxRight = nums[nums.length-1];
        List<Integer> result = new ArrayList<>();
        result.add(maxRight);

        for(int i = nums.length-2; i>=0; i--){
            if(nums[i] >= maxRight){
                maxRight = nums[i];
                result.add(maxRight);
            }
        }
        Collections.reverse(result);
        System.out.println(result);
    }
}
