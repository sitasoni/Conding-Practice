package BasicProblemSolving.array;

public class SecondLargestElement {
    // Write a Java program to find the second-largest distinct element in an array.
    public static void main(String[] args) {
        int [] nums = {10, 25, 8, 45, 30};
        int largest = Integer.MIN_VALUE;
        int result = Integer.MIN_VALUE;

        for (int num : nums) {
            if (num > largest) {
                result = largest;
                largest = num;
            }
            else if(num < largest && num > result){
                result = num;
            }
        }
        if (result == Integer.MIN_VALUE) {
            System.out.println("No second distinct largest element found");
        } else {
            System.out.println("Second largest: " + result);
        }
    }
}
