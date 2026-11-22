package Info;

public class ReverseInterger {
    int num = 657;
    public static void main(String[] args) {

        String str = "hello \nmaam";

        // Note: replace(" ", "") removes ordinary spaces only. 
        // For general whitespace (tabs and newlines), use replaceAll("\\s+", "").
        
        System.out.println("Original : " + str);
        str = str.replace(" ", "");
        System.out.println("White SPace removed : " + str);
        str = str.replaceAll("\\s+", "");
         System.out.println("New line removed : " + str);
        
    }
}
