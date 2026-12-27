package O3_JavaRivision;

public class Rivision2 {
    String name = "Ikram";
    int age = 29;
    public Rivision2(){
        System.out.println("This is constructor");
    }
    Rivision2(int a , int b){
        System.out.println(a+b);
    }
    Rivision2(int a, int b, int c ){
        System.out.println(a);
    }

    void Display(Rivision2 obj){
        System.out.println("Object data calling : "+obj.age+" --> "+obj.name);
    }
    public static void main(String[] args) {
        Rivision2 obj = new Rivision2();
        Rivision2 obj2 = new Rivision2(10,20);
        obj2.Display(obj2);
        obj.Display(obj);

    }
}
