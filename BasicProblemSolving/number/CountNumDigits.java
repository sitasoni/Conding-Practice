package BasicProblemSolving.number;

public class CountNumDigits {
    public static void main(String[] args) {
        int num = 7348;
        int digitCount = 0;

        while (num > 0) {
            num = num / 10;
            digitCount++;
        }
        System.out.println("Result : " + digitCount);
    }
}
