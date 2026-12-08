package Composition;

class Animal{
    void eat(){
        System.out.println("Animal is eating");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("Dog is barking");
    }
}

class Vehicle{
    void start(){
        System.out.println("Vehicle is starting");
    }
}
 // COMPOSITION
class Engine{
    void start(){
        System.out.println("Engine is starting");
    }
}
class Car{
    Engine engine = new Engine();
    void startCar(){
        engine.start();
    }
}

// COMPOSITION 
class Processor{
    void process(){
        System.out.println("processing.....");
    }
}

class Macbook{
    Processor processor = new Processor();
    void run(){
        processor.process();
    }
}

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog();
        Car car1 = new Car();

        dog.eat();
        dog.bark();
    }
}
