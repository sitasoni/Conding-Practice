package BasicProblemSolving.string;

public class PalindromeString {
    public static void main(String[] args) {
        String str = "MADAMq";

        StringBuilder rev = new StringBuilder();

        for(int i = str.length()-1; i>=0; i--){
            rev.append(str.charAt(i));
        }
        System.out.println(str.contentEquals(rev) ? "palindrome" : "Not a palindrome");
    }
}
