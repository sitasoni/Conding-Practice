package BasicProblemSolving.java;

class Vehicle{
    void start(){
        System.out.println("Vehicle starts");
    }
}

class Car extends Vehicle{
    void drive() {
        System.out.println("I know how to drive");
    }
    @Override
    void start(){
        System.out.println("Vehicle starts \n overriden");
    }
}

public class Inheritance {
    public static void main(String[] args) {
        Car car = new Car();
        car.drive();
        car.start();
    }
}
