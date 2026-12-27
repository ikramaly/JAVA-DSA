package O3_JavaRivision.OOPs;

public class TestInheritanace {
    public static void main(String[] args) {
        System.out.println("Test Inheritance");
        InheritanceAnimals a1 = new InheritanceAnimals();
        Species species1 = new Piegons();
        // here methods will be called of the piegons. this concept is called dispatcher
        species1.fly();
//        Piegons piegons2 = new Species(); // this is not possible.




    }
}
