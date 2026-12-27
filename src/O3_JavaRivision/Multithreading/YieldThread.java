package O3_JavaRivision.Multithreading;

public class YieldThread extends  Thread{
    @Override
    public void run() {
        for (int i=0; i<10; i++){
            System.out.println(Thread.currentThread().getName()+" ---> "+i);
            Thread.yield();// now current thread will say if any thread is ready you can give
            // the chance to them. its totally depend to the thread schedular.
        }
    }
}

class ThreadDemo {
    public static void main(String[] args) {
        YieldThread t1 = new YieldThread();// thread obj ready for creating
        YieldThread t2 = new YieldThread(); // thread is ready for creating
        t1.start(); // created and called by jvm automa.
        t2.start();// created and called by jvm automa.
    }

}