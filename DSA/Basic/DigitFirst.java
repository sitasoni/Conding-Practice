package DSA.Basic;

public class DigitFirst {
    public static void main(String[] args) {
        int num = 345;

        while(num >= 10){
            num = num/10;
        }

        System.out.println("Result : " + num);
    }
}
