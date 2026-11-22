package DSA.Basic;

import kotlin.io.encoding.Base64;

import java.util.Scanner;

class Dummy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int day = sc.nextInt();
        sc.close();

        int num1 = 100, num2 = 20;
        System.out.println("Greatest : " + (num1 > num2 ? num1 :num2));
    }
}