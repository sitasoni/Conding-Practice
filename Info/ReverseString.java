package Info;

/**
 * ReverseString
 */
public class ReverseString {
    public static void main(String[] args) {
        String str = "Infosys";
        String rv = "";

        // for (int i = 0; i < str.length(); i++) {
        //     rv = str.charAt(i) + rv;
        // }
        // System.out.println("Result : " + rv);

        char[] arr = str.toCharArray();
        int left = 0;
        int right = arr.length-1;

        while (left < right){
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        System.out.println("Result : " + new String(arr));
    }
}