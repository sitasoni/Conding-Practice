package BasicProblemSolving.number;

public class FactorialNumber {
    public static void main(String[] args) {
        int num = 19;

        // int till 12! & long till 20!
        // interview tip -> Use BigInteger for number > 20 instead of long/int

        if (num < 0) System.out.println("Factorial is not defined for -ve number");
        else if (num > 20) System.out.println("Number is too large");
        else {
            int factorial = 1;
            for (int i = num; i >= 1; i--) {
                factorial *= i;
            }
            System.out.println(num + "! : " + factorial);
        }
    }
}
