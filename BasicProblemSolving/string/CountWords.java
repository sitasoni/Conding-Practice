package BasicProblemSolving.string;

public class CountWords {
    public static void main(String[] args) {
        // Write a Java program to count the total number of words in a sentence.
        // str.split("\\s+");
        // means split the string wherever one or more consecutive whitespace characters occur.

        String str = "Java is easy to learn";
        str = str.trim();
        int count = str.isBlank() ? 0 : str.split("\\s+").length;
        System.out.println("Total Words : " + count);
    }
}
