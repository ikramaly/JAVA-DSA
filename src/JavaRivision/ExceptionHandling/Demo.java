package JavaRivision.ExceptionHandling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Demo {
    public static void main(String[] args) {
//        System.out.println("hello arjun");
        try{
            FileInputStream fileInputStream = new FileInputStream("txt");
        }catch (IOException e){
            System.out.println(e.getMessage());
        }

    }
}
