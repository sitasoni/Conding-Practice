package BasicProblemSolving.string;

import javax.swing.text.html.StyleSheet;

public class VowelConsonant {
    public static void main(String[] args) {
        String str = "Hello Java";
        System.out.println(str);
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
