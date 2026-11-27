package BasicProblemSolving.number;

public class DigitFirst {
    public static void main(String[] args) {
        int num = 106485;
        while (num >= 10) {
            num = num / 10;
        }
        System.out.println("Result : " + num);
    }

}
