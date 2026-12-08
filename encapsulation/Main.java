// encapsulation -> process of bundling data and methods that operate on that data inside a class while restricting direct 
// access to the internal state.
// 1. Data Hiding -> private -> Use private fields to prevent direct access from outside the class

package encapsulation;
class BankAccount{
    private double balance;

    public double getBalance(){
        return balance;
    }

    public void deposit(double amount){
        if(amount > 0){
            balance += amount;
        }
    }

    public void withdraw(double amount){
        if(amount > 0 && amount <= balance){
            balance -= amount;
        }
    }
}

class Student1{
    private int marks;

    public void setMarks(int marks){
        if(marks >= 0 && marks <= 100){
            this.marks = marks;
        }else{
            System.out.println("Invalid marks");
        }
    }

    public int getMarks(){
        return marks;
    }
}

public class Main{
    public static void main(String[] args){
        BankAccount account = new BankAccount();
        // account.balance = 1000;
        // account.balance = -5000; //invalid balance
        // System.out.println(account.balance);

        account.deposit(3000);
        account.withdraw(300);
        System.out.println(account.getBalance());

        Student1 student = new Student1();
        student.setMarks(85);
        System.out.println(student.getMarks());
    }
}