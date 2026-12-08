package abstraction;

abstract class Animal1{
    abstract void sound();

    void eat(){
        System.out.println("Animal is eating...");
    }
}

class Dog extends Animal1{
    @Override 
    void sound(){
        System.out.println("Dog barks");
    }
}

public class demo1 {
    public static void main(String[] args){
        Dog dog = new Dog();
        dog.sound();
        dog.eat();
    }
} 
