package BasicProblemSolving.basic;

public class GreatestThree {
    public static void main(String[] args) {
        int a = 40, b = 40, c = 15;

        if (a >= b && a >= c) {
            System.out.println("Greater : " + a);
        } else if (b >= a && b >= c) {
            System.out.println("Greater : " + b);
        } else System.out.println("Greater : " + c);
    }
}
