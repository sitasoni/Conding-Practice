package BasicProblemSolving.basic;

public class ValidTrangle {
    public static void main(String[] args) {
        int angleA = 20, angleB = 30, angleC = 90;

        if((angleA > 0 && angleB > 0 && angleC > 0) && angleA + angleB + angleC == 180) System.out.println("Valid");
        else System.out.println("not Valid");
    }
}
