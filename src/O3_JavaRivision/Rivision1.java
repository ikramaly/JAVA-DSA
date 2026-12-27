package O3_JavaRivision;

public class Rivision1 {
    public static void main(String[] args) {
        Rivision1 obj1 = new Rivision1();
        obj1.display();
        obj1.display();
        Demo1.main(args);
        Demo1 obj2 = new Demo1();
        obj2.show1();
        System.out.println(obj2.show1());
    }
     public void display(){
        System.out.println("Hello My Name is Ikram Ali.");
    }

}
class Demo1{
     int show1(){
        return 1+2;
    }

    public static void main(String[] args) {
        Demo1 obj1 = new Demo1();
        System.out.println(obj1.show1());
        System.out.println("main Method execute with the help of Main Public class its possible.");
    }
}
