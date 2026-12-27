package O3_JavaRivision.OOPs;

public abstract class AbstructDemo {
    abstract void  sound();// there is no body it means is a abstruct method.
    public void eat(){
        System.out.println("Animal is eating.");
    }
    abstract void fly();
}

class Dog extends AbstructDemo{
    @Override
    void sound(){
        System.out.println("Dog is Bark.");
    }
    @Override
    void fly(){
        System.out.println("Dog is not fly.");
    }

    public static void main(String[] args) {
//        AbstructDemo abstructDemo = new AbstructDemo();
        Dog dog = new Dog();
        dog.fly();
        dog.eat();
        dog.sound();
    }
}