package JavaRivision.OOPs;

public class Car {
    String name;
    int  speed;
    Car(String name, int speed){
        this.name = name;
        this.speed = speed;
        System.out.println("Para constructor called.");
        System.out.println("----------------");
    }

    public static void main(String[] args) {
        Car c1 = new Car("Toyota",200);// it means we cant crate the obj without given the parameter in this class obj.
        Car c2 = new Car("Maruti",100);
        Car c3 = new Car("Nano",900);
        // but if we want to access the value of the obj we cant access bcz does not have data right now.
        System.out.println(c1.name);
        System.out.println(c2.name);
        System.out.println(c3.name);
        System.out.println("----------------");
        c1.run(c1);
        c2.run(c2);
        c3.run(c3);
    }
    void run(Car c){
        System.out.println("Car name is : "+c.name+" speed is : "+c.speed);
    }
}
