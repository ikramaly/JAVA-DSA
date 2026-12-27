package O3_JavaRivision.Multithreading;

public class JoinDemoThread extends Thread{
    @Override
    public void run() {
        for (int i=1; i<=2; i++) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(getName()+" --> "+i);
        }
        System.out.println("------------------------------------");
    }
}

class Demo1{
    public static void main(String[] args) throws InterruptedException {
        JoinDemoThread thread = new JoinDemoThread();
        JoinDemoThread thread1 = new JoinDemoThread();
        thread1.setName("child Thread-1");
        thread.start();// thread will be auto start.
        thread.join();
        thread1.start();
        thread1.join();
        System.out.println("---main thread-----");
        System.out.println("---main thread-----");
        System.out.println("---main thread-----");
        System.out.println("---main thread-----");
        // this is the concept of join in thread.
    }
}