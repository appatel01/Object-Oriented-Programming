package inheritance;

class Animal // parent class
{
    void sound(){
        System.out.println("Animal makes a sound");
    }
    void eat(){
        System.out.println("eating...");
    }
}

class Dog extends Animal // sub class
{
    //void bark(){
    //    System.out.println("barking...");
    //}
    void sound(){
        super.sound();
        System.out.println("Dog barks");
    }
}
public class main {
    public static void main(String[] args){
        Dog dog = new Dog();
        dog.eat();
        dog.sound();
    }
}
