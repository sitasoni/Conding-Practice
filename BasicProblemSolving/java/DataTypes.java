package BasicProblemSolving.java;

import javax.naming.Name;

public class DataTypes {
    /*
    Your name, age, salary and employment status.
    One local variable.
    Two instance variables.
    One static variable.
    Print all their values.
    */
    static String employmentStatus = "Yes";
    int age = 25;
    double salary = 30000.0;

    static DataTypes obj = new DataTypes();

    public static void main(String[] args) {
        String name = "Sita";
        System.out.print("Name : " + name + "\nAge : " +obj.age + "\nSalary : " + obj.salary + "\nEmployment status : " + employmentStatus);
    }
}
