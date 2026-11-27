package BasicProblemSolving.number;

import java.util.Scanner;

public class DigitInteger {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int num = sc.nextInt();
        sc.close();
        int count = 0;

        if(num == 0) count = 1;
        if(num < 0) num = Math.abs(num);

        while (num > 0){
            count++;
            num /= 10;
        }
        System.out.println("Result : "+ count);
    }
}
