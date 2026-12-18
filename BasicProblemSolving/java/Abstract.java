package BasicProblemSolving.java;

abstract class Vehicles{
    abstract void start();
}

class Cars extends Vehicles{
    @Override
    void start() {
        System.out.println("This is car");
    }
}
class Bikes extends Vehicles{
    @Override
    void start() {
        System.out.println("This is bike");
    }
}

public class Abstract {
    public static void main(String[] args) {
        Cars car = new Cars();
        Bikes bike = new Bikes();

        Vehicles veh1 = new Cars();
        Vehicles veh2 = new Bikes();

        car.start();
        bike.start();

        // Runtime Polymorphism
        veh1.start();
        veh2.start();
    }
}
