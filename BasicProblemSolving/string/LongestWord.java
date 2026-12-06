package BasicProblemSolving.string;

public class LongestWord {
    public static void main(String[] args) {
        String str = "Java is a powerful programming language";
//        String str = " ";

        if(str == null || str.trim().isEmpty()){
            System.out.println("No word found!");
            return;
        }
        String[] words = str.split("\\s+");
        String result = words[0];

        for (String word : words) {
            if (word.length() > result.length()) {
                result = word;
            }
        }
        System.out.println("Longest word : " + result);
    }
}
