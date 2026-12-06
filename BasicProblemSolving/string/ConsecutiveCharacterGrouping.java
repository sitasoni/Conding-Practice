package BasicProblemSolving.string;

public class ConsecutiveCharacterGrouping {
    // Write a Java program to compress a string by replacing consecutive
    // repeated characters with the character followed by its frequency.
    // Input -> "aaabbc"
    // Output -> "a3b2c1"

    public static void main(String[] args) {
        String str = "aaabbc";
        StringBuilder result = new StringBuilder();
        int count = 1;

        for(int i = 0; i< str.length(); i++){
            if(i == str.length() -1 || str.charAt(i) != str.charAt(i + 1)) {
                result.append(str.charAt(i)).append(count);
                count = 1;
            }
            else count++;
        }
        System.out.println(result);
    }
}
