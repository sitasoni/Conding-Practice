package BasicProblemSolving.string;

public class CountSubstrings {
    // Mathematical formula
    // Total Substrings = n(n+1)/2

    public static void main(String[] args) {
        String str = "abcd";
        int count = 0;

        for(int i = 0; i <str.length(); i++){
            for(int j = i+1; j <= str.length(); j++){
                count++;
                System.out.print(str.substring(i,j) + " ");
            }
        }
        System.out.println("Total Substring : " + count);
    }
}
