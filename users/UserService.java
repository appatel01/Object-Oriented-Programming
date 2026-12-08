package users;

public class UserService{
    public void printRole(){
        User user = new User();
        System.out.println(user.role);
    }
    public static void main(String[] args){
        UserService userService = new UserService();
        userService.printRole();
    }
}