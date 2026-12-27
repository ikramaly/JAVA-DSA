package O3_JavaRivision.Multithreading;

public class MyThread extends Thread {
    @Override
    public void run() {
//        System.out.println("Thread is running..");
        for (int i = 0; i<5; i++){
            System.out.println("Thread is running ==========");
        }
    }
    public static void main(String[] args) {
        MyThread t1 = new MyThread();// it means new thread is created.
        t1.start();// it means jvm create the thread and called,
        // this is called independent thread.
        System.out.println("Thread Name : "+Thread.currentThread().getName());
    }
}
