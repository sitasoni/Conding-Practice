package BasicProblemSolving.string;

public class CountVowelConsonant {
    public static void main(String[] args) {
        String str = "Hello Java";
        int vowel = 0, consonant = 0;

        for(int i = 0; i < str.length(); i++){
            if(Character.isLetter(str.charAt(i))){
                char ch = Character.toLowerCase(str.charAt(i));
                if(ch == 'a' || ch == 'e'|| ch == 'i' || ch == 'o' || ch == 'u') vowel++;
                else consonant++;
            }
        }
        System.out.println("Total Vowel : " + vowel);
        System.out.println("Total Consonant : " + consonant);
    }
}
