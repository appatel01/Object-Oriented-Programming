public class Constructor {
    public static void main(String[] args){

        School s1 = new School("SOS", "pink");
        System.out.println(s1.name);
        System.out.println(s1.color);

        child c1 = new child("Radha");
        System.out.println(c1.SayHelloToName());
        child c2 = new child("Seeta");
        System.out.println(c2.SayHelloToName());
    }
}

class School{
    String name;
    String color;

    School(String name, String color) {
        this.name = name; // ----> here this is representing the current object that (this -> s1,s2 only)
        this.color = color;
    }
}

class child{
    String name;

    child(String name){
        this.name = name;
    }
        String SayHelloToName(){
        return "Hello" + " " + this.name;
    }
}