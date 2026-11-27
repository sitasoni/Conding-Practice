package BasicProblemSolving;

import java.util.Scanner;

class ABC {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        sc.close();

        int count = 0;
        while(num > 0){
            count++;
            num /= 10;
        }
        System.out.println("result : " + count);
    }
}