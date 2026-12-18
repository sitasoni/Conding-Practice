package BasicProblemSolving.java;

class Animal{
    void sound(){
        System.out.println("Animal can sound");
    }
}
class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("Dog can bark");
    }
}
class Cat extends Animal{
    @Override
    void sound(){
        System.out.println("Cat can meow");
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        Animal dog = new Dog();
        Animal cat = new Cat();
        dog.sound();
        cat.sound();
    }
}
