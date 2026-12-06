package BasicProblemSolving.array;

public class CountEvenOdd {
    public static void main(String[] args) {
        int [] nums = {10, 15, 20, 25, 30, 35};
        int evenCount = 0, oddCount = 0;

        for (int num : nums) {
            if (num % 2 == 0) evenCount++;
            else oddCount++;
        }
        System.out.println("Even : "+ evenCount + "\nOdd : " + oddCount);
    }
}
