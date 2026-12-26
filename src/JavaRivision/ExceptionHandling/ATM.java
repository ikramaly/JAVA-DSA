package JavaRivision.ExceptionHandling;

import java.security.spec.ECField;

public class ATM {
    public static void main(String[] args){
        try{
//            ageCheck(10);
            greet();
            System.out.println("Hello");
            ageCheck(89);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Last one line");

    }
    static void ageCheck(int age) throws Exception{
        if (age<=0){
            throw new AgeCheckException("Invalid Age.");
        }if (age>18){
            throw new AgeCheckException("Teenager.");
        }if (age<18 && age>0){
            throw new AgeCheckException("Under Age.");
        }
    }
    static void greet(){
        System.out.println("hello G");
    }
}
class AgeCheckException extends Exception {
    AgeCheckException(String msg){
        super(msg);
    }
}