package BasicProblemSolving.basic;

public class LeapYear {
    public static void main(String[] args) {
        int year = 1304;
        if((year %  4 == 0 && year % 100 != 0) || year % 400 == 0){
            System.out.println("Leap Year");
        }
        else {
            System.out.println("not a Leap Year");
        }
    }
}
