package BasicProblemSolving.string;

public class CheckStringsRotations {
    public static void main(String[] args) {
        String str1 = "ABCD";
        String str2 = "CDAB";

        boolean isRoration = false;
        if(str1.length() == str2.length()) {
            String str = str1 + str1;
            isRoration = str.contains(str2);
        }
        System.out.println( isRoration? "Yes" : "No");
    }
}
