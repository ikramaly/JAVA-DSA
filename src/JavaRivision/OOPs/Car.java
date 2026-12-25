package JavaRivision.OOPs;

import java.util.concurrent.ConcurrentLinkedQueue;

public class Car {
    String name;
    int  speed;
    Car(){
        this("Unknown",0);
    }
    Car(String name, int speed){
        this.name = name;
        this.speed=speed;
    }

    public static void main(String[] args) {
        Car c1 = new Car();// this is default constructor
        Car c2 = new Car("Maruti",90);// this is para constructor.
        System.out.println(c1.name+" "+c1.speed);
        System.out.println(c2.name+" "+c2.speed);
        c1.carDetails(c1);
    }
    void carDetails(Car c){
        System.out.println("Car name : "+name+" Car speed : "+speed);
        display(this);
    }
    void display(Car c ){
        System.out.println("Hello "+c.name);
    }

}
