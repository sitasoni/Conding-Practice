package BasicProblemSolving.number;

public class ArmstrongNumber {
    // also known as narcissistic number or pluperfect digital invariant
    public static void main(String[] args) {
        int num = 0;

        if(num==0) System.out.println("Armstrong number");
        else {
            int org = num;
            int totalDigit = 0;
            while (num > 0) {
                totalDigit++;
                num /= 10;
            }
            num = org;
            double result = 0;

            while (num > 0) {
                int digit = num % 10;
                result =  (result + Math.pow(digit, totalDigit));
                num /= 10;
            }
            System.out.println(result == org ? "Armstrong number" : "not Armstrong number");
        }
    }
}
