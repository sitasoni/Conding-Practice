package BasicProblemSolving.number;

public class NumberReverse {
    public static void main(String[] args) {
        int num = -765100;
        int revNum = 0;
        int sign = 1;

        if(num < 0){
            num = Math.abs(num);
            sign = -1;
        }

        while (num > 0){
            int lastDigit = num % 10;
            revNum = revNum * 10 + lastDigit;
            num /= 10;
        }
        System.out.println("Result : " + revNum * sign);
    }
}
