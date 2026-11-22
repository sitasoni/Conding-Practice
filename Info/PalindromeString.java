package Info;

public class PalindromeString {
    public static void main(String[] args) {
        String str = "MADrAM";

        int left =0;
        int right = str.length()-1;
        boolean isPalindrome = true;

        while(left < right){
            if(str.charAt(left) != str.charAt(right)){
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }
        System.out.println(str + (isPalindrome? " is palindrome.":" is not palindrome."));
    }
}
