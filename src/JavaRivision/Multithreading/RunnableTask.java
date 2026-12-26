package JavaRivision.Multithreading;

public class RunnableTask {
    public static void main(String[] args) {
        EvenThread evenThread = new EvenThread();
        OddThread oddThread = new OddThread();
        Thread t1 = new Thread(evenThread);
        Thread t2 = new Thread(oddThread);
        t2.start();
        t1.start();
    }
}
class EvenThread implements Runnable{
    @Override
    public void run() {
        for (int i =2;i<=10; i+=2){
            System.out.println("Even : "+i);
        }
    }
}
class OddThread implements Runnable{
    @Override
    public void run() {
        for (int i =1;i<=10; i+=2){
            System.out.println("Odd : "+i);
        }
    }
}
