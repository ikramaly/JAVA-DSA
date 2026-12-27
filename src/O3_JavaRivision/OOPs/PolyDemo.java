package O3_JavaRivision.OOPs;

public class PolyDemo {
    public static void main(String[] args) {
        PolyDemo m1 = new PolyDemo();
        m1.add();
        m1.add(10,23,43);
        System.out.println(m1.add(99,101));
        m1.add(20,20);
        System.out.println(m1.add(29,30.23));
    }
    int add(int a, int b){
        return a+b;
    };
    void add(){
        System.out.println("Hello add");
    }
    void add(int a, int b, int c){
        System.out.println(a+b);
    }
    double add(double a, double b){
        return a+b;
    }
}
