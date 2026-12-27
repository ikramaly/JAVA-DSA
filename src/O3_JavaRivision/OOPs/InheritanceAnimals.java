package O3_JavaRivision.OOPs;

class  Species {
    void fly() {
        System.out.println("Flying supported.");
    }
    Species(){
        System.out.println("Species Constructor");
    }
}

public class InheritanceAnimals extends Species {
    void sound(){
        System.out.println("Animal is making sound");
    }
    InheritanceAnimals(){
        super();
        System.out.println("Inheritence Animals Constructor");
    }
}
class Piegons extends  Species{
    @Override
    void fly(){
        System.out.println("Are kabutar to ude yrr");
    }
    Piegons(){
        super();
        System.out.println("Piegons constructor");
    }
}