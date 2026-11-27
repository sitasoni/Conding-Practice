package BasicProblemSolving.number;

public class NumberPrime {
    public static void main(String[] args) {
        int num = 0;
        boolean isPrime = true;

        if(num <= 1) isPrime = false;

        for (int i = 2; i * i <= num; i++){
            if(num % i == 0){
                isPrime = false;
                break;
            }
        }
        System.out.println("Result : " + (isPrime? "Prime" : "Not prime"));
    }
}
