package O3_JavaRivision.Multithreading;

public class RunnableTask {
    public static void main(String[] args) {
        EvenThread evenThread = new EvenThread();
        OddThread oddThread = new OddThread();
        Thread t1 = new Thread(evenThread);
        Thread t2 = new Thread(oddThread);
        t1.setName("Thread-t1");
        t2.setName("Thread-t2");
        t1.setPriority(Thread.MIN_PRIORITY);// it have min prio.
        t2.setPriority(Thread.MAX_PRIORITY);// it have max prio
        t1.start();
        t2.start();
//        t2.start();
//        t2.start();

    }
}
class EvenThread implements Runnable{
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getPriority());
    }
}
class OddThread implements Runnable{
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getPriority());
    }
}
