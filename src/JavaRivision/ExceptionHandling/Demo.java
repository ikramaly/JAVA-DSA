package JavaRivision.ExceptionHandling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Demo {
    public static void main(String[] args) {
        System.out.println("main() is calling ------------");
        try {
            m1();
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            System.out.println("Finally error caught.");
        }
    }
    static void m1() throws FileNotFoundException{
        System.out.println("m1() is calling......");
        m2();
    }
    static void m2() throws FileNotFoundException{
        System.out.println("m2() is calling -----------");
        m3();
    }
    static void m3() throws FileNotFoundException{
        System.out.println("m3() method is calling.....");
        FileReader fileReader = new FileReader("ikram.txt");
    }
}
