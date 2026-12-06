package BasicProblemSolving.string;

public class CountOccurrencesSubString {
    // Write a Java program to count how many times a given substring occurs in a string.
    public static void main(String[] args) {
        String str = "abababa";
        String sub = "aba";
        int count = 0;

        for(int i = 0; i <= str.length() - sub.length(); i++){
//            if(str.substring(i,i+sub.length()).equals(sub)){
            if(str.startsWith(sub, i)){
                count++;
            }
        }
        System.out.println(sub + " : " + count);
    }
}
