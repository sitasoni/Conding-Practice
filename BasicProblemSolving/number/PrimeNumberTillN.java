package BasicProblemSolving.number;

import java.util.Scanner;

public class PrimeNumberTillN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();

        for(int num = 1; num <= n; num++){
            boolean isPrime = true;
            if(num == 1) isPrime = false;

            for(int i = 2; i * i <= num;i++){
                if(num % i == 0){
                    isPrime = false;
                    break;
                }
            }
            System.out.println(num + " is " + (isPrime ? "prime" : "not prime"));
        }
    }
}
