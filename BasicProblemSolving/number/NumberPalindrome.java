package BasicProblemSolving.number;

public class NumberPalindrome {
    public static void main(String[] args) {
        int num = 0;
        int org = num;
        int rev = 0;

        if(num < 0) Math.abs(num);

        while (num >0){
            int digit = num % 10;
            rev = (rev * 10) + digit;
            num /= 10;
        }
        System.out.println("Result : " + ((rev == org)? "Plindrome" : "Not plindrome"));
    }
}
