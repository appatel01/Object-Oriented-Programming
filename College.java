// STATIC KEYWORD -> belongs to the class not to a specific object

class Student3{
    static String college = "Amity Noida";
    String name;

    static void show(){
        //System.out.println(name); ---> This will cause an error because 'name' is not static
    }
}

class Mathutils{
    static int add(int a, int b){
        return a + b;
    }
}

class DataBase{
    static{
        System.out.println("Initialising Database.....");
    }
}

class Outer {
    static class Inner{
        void show(){
            System.out.println("Inside Inner class");
        }
    }
}

public class College {
    public static void main(String[] args) {
        Student3 student1 = new Student3();
        Student3 student2 = new Student3();

        student1.name = "Anushka";
        student2.name = "Anshika";

        System.out.println(Student3.college);

        int result = Mathutils.add(5, 10);
        System.out.println(result);

        Outer.Inner inner = new Outer.Inner();
        inner.show();
    }
}