package BasicProblemSolving.string;

public class RemoveWhiteSpaces {
    public static void main(String[] args) {
        String str = "Java is easy";
        StringBuilder result = new StringBuilder();

        for(int i =0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(Character.isWhitespace(ch)){
                continue;
            }
            result.append(ch);
        }
        System.out.println(result);
    }
}
