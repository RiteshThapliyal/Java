package MultiThreading.BasicThreadsWorking;

public class SecondThread extends Thread{
    @Override
    public void run(){
        for (int i = 1; i <= 100; i++){
            System.out.println("Ritesh");
            System.out.println(Thread.currentThread().getName());
        }
    }
}

class AnotherThread2 implements Runnable{
    @Override
    public void run(){
        for (int i = 1; i <= 10; i++){
            System.out.println("World");
        }
    }
}
