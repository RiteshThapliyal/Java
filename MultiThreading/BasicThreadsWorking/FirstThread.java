package MultiThreading.BasicThreadsWorking;

public class FirstThread extends Thread{
    @Override
    public void run(){
        for (int i = 1; i <= 100; i++){
            System.out.println(i);
            System.out.println(Thread.currentThread().getName());
        }
    }
}

class AnotherThread1 implements Runnable{
    @Override
    public void run(){
        for (int i = 1; i <= 10; i++){
            System.out.println("Hello");
        }
    }
}
