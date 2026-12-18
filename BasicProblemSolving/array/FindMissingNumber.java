package BasicProblemSolving.array;

public class FindMissingNumber {
    // An array contains numbers from 1 to n, but one number is missing. Find that missing number.
    public static void main(String[] args) {
        int[] nums = {1, 2, 4, 5, 6};
        int n = 6;

        int expectedSum = (n* (n+1))/2;
        int currentSum = 0;
        for(int i = 0; i < nums.length; i++){
            currentSum += nums[i];
        }
        System.out.println("Missing num : "+ (expectedSum - currentSum));
    }

    /* Interview tip
    This approach works when:
            - Numbers are from 1 to n.
            - Exactly one number is missing.
            - There are no duplicate numbers.
    For very large integer ranges, consider using long to avoid integer overflow in the sum calculation.
    */
}

