package BasicProblemSolving.string;

import java.util.HashMap;

public class MaximumOccurringCharacter {
    public static void main(String[] args) {
        String str = "jav";
        HashMap<Character, Integer> map = new HashMap<>();
        int maxFrequency = 0;
        char maxOccuringChar = ' ';

        for(int i = 0; i < str.length(); i++){
            char ch = Character.toLowerCase(str.charAt(i));
            if(Character.isLetter(ch)){
                map.put(ch, map.getOrDefault(ch,0)+1);
            }
        }
        for(Character ch : str.toLowerCase().toCharArray()){
            if(maxFrequency < map.get(ch)){
                maxFrequency = map.get(ch);
                maxOccuringChar = ch;
            }
        }
        if(maxFrequency == 0){
            System.out.println("No letter found");
        }
        else {
            System.out.println("Max Occurring Char : " + maxOccuringChar);
            System.out.println("Frequency : " + maxFrequency);
        }
    }
}
