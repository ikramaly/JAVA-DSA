package O3_JavaRivision.Multithreading;

public class SleepThread extends Thread{
    @Override
    public void run() {
        for (int i=0; i<1; i++){
            System.out.println(getName()+" : "+i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e.getMessage());
            }
//            System.out.println("Hiiiiiiiiii");
        }
    }
}
class Demo {
    public static void main(String[] args) throws InterruptedException {
        SleepThread thread0 = new SleepThread();
        SleepThread thread1 = new SleepThread();
        thread0.setName("Child-0 thread");
        thread1.setName("Child-1 Thread");
        thread0.start();
        thread1.start();
        Thread.sleep(1000);
        System.out.println("main hii method");
    }
}