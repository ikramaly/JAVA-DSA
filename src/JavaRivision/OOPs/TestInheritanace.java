package JavaRivision.OOPs;

public class TestInheritanace {
    public static void main(String[] args) {
        System.out.println("Test Inheritance");
        InheritanceAnimals a1 = new InheritanceAnimals();
        System.out.println("This is parent class methods.----------------------");
        a1.eat();
        a1.sound();
        Dog dog = new Dog();
        System.out.println("THis is Dog class data----------------------");
        dog.eat();
        dog.sound();
        System.out.println("This is overriding data of the dog");


    }
}
