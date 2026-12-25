package JavaRivision.OOPs;

public class InheritanceAnimals {
    void sound(){
        System.out.println("Animal is making sound");
    }
    void eat(){
        System.out.println("Animal is Eating");
    }
}
class Dog extends InheritanceAnimals{
    @Override
    void sound() {
        System.out.println("Dog make sound is barking.....");;
    }
    @Override
    void eat(){
        System.out.println("Dog is eating.");
    }
}
