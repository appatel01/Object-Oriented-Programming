public class AccessModifier {
    public static void main(String[] args){
        // there are 4 access levels -> default, private, public, protected
        // 1. private ->can only be accessed inside the same class 
        //System.out.println(user.password); -> it couldn't be visible as it is private

        // 2. default ->
        // System.out.println(user.name); 

        // 3. Protected -> can only be accessed inside same class, package , subclasses and even if subclass belongs to another package
    }
    // class User{
    //     private String password = "secret234";
    //     String name = "Ram";
    // }
}
