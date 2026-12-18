package BasicProblemSolving.basic;

public class FibonacciSeries {
    public static void main(String[] args) {
        int n = 7;
        int a = 0, b = 1;

        int i = 1;

        while (i <= n){
            System.out.print(a + " ");
            int c = a+ b;
            a = b;
            b = c;
            i++;
        }
    }
}
