package BasicProblemSolving.string;

public class StringsContainsOnlyDigits {
    public static void main(String[] args) {
        String str = " ";
        boolean hasOnlyDigit = true;

        if(str.length()<1){
            System.out.println("String is empty");
            return;
        }

        for(int i = 0; i< str.length(); i++){
            char ch = str.charAt(i);
            if(!Character.isDigit(ch)) {
                hasOnlyDigit = false;
                break;
            }
        }
        System.out.println(hasOnlyDigit? "Yes" : "No");
    }
}
