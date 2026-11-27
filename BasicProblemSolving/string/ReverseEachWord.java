package BasicProblemSolving.string;

public class ReverseEachWord {
    // Write a Java program to reverse each word individually
    // while keeping the original word order.

    public static void main(String[] args) {
        String str = "Java is easy to learn";
        str = str.trim();
        String[] words = str.split("\\s+");

        for(String word : words){
//            for(int i = word.length()-1; i>=0; i--){
//                System.out.print(word.charAt(i));
//            }
//            System.out.print(" ");

            System.out.print(new StringBuilder(word).reverse() + " ");  // using StringBuilder.reverse() method
        }
    }
}
