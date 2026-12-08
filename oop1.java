public class oop1 {
    public static void main(String[] args) {
        System.out.println("Hello World");
        System.out.println("");

        Car car1 = new Car(); // new Car()-> it makes an object
        Car car2 = new Car();
        Car car3 = new Car();

        car1.brand = "BMW";
        car2.brand = "Mercedes";
        car3.brand = "Audi";

        car1.color = "Red";
        car2.color = "Blue";
        car3.color = "Black";
        
        System.out.println("CAR1: ");
        System.out.println(car1.brand);
        System.out.println(car1.color);
        car1.drive();
        System.out.println("");

        System.out.println("CAR2: ");
        System.out.println(car2.brand);
        System.out.println(car2.color);
        car2.drive();
        System.out.println("");

        System.out.println("CAR3: ");
        System.out.println(car3.brand);
        System.out.println(car3.color);
        car3.drive();
        System.out.println("");

        Student s1 = new Student();
        s1.name = "Ram";
        s1.age = 22;
        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.id);
        s1.study();

    }
}

class Car {
    String brand;
    String color;

    void drive() {
        System.out.println("Driving the car");
    }
}

class Student {
    String name; // instance field
    int age; // instance field

    static int count; // static field -> Belong only to the class , we can't make object through this
    final int id = 101; // final field -> value can't be changed

    void study(){
        System.out.println("Student is studying");
    }
}