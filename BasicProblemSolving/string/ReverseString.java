package BasicProblemSolving.string;

public class ReverseString {
    public static void main(String[] args) {
        String str = "Sita Soni";

        for(int i = str.length()-1; i >= 0; i--){
           System.out.print(str.charAt(i));
        }
    }
}
