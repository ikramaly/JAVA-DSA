package O3_JavaRivision.Multithreading;

class Counter{
    static int count;
    synchronized public static void increment(){
        count++; // now only one thread can use now this sync method.
    }
}
public class SyncThread extends Thread{
    @Override
    public void run() {
        for (int i=1; i<=5; i++){
            Counter.increment();
            System.out.println(getName()+" : ---------------");
        }
//        System.out.println("Total Count : "+c.count);
    }
}
class SyncThread2 extends Thread{
    @Override
    public void run() {
        for (int i=1; i<=5; i++){
            Counter.increment();
            System.out.println(getName()+" : (()()()()()()())()()()");
        }
//        System.out.println("Total Count : "+c.count);
    }
}
class Main{
    public static void main(String[] args) throws InterruptedException {
//        Counter c = new Counter();
        SyncThread t1 = new SyncThread();
        SyncThread2 t2 = new SyncThread2();
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("--------------------");
        System.out.println("Total Count : "+Counter.count);
    }
}