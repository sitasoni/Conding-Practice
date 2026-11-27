package BasicProblemSolving.string;

public class ReverseWordOrder {
    // Write a Java program to reverse the order of words in a sentence, without reversing individual words.
    // input -> Java is easy to learn
    // output -> learn to easy is Java

    public static void main(String[] args) {
        String str = "Java is easy to learn";
        str = str.trim();
        String[] word = str.split("\\s+");

        for(int i = word.length-1; i >= 0; i--){
            System.out.print(word[i] + " ");
        }
    }
}
