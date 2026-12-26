package JavaRivision.ExceptionHandling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Demo {
    public static void main(String[] args) {
        try {
            withdraw(5660);
            withdraw(5660);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
    static void withdraw(int money) throws Exception{
        if (money>500){
            try {
                throw new Exception("Insufficient Balance.");
            }catch (Exception e){
                System.out.println(e.getMessage());
            }
        }if(money<=500 && money>0){
            throw new Exception("withdraw success.");
        }if(money<0) {
            throw new Exception("Invalid Amount.");
        }
    }



}
