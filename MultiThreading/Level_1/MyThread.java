package MultiThreading.Level_1;

public class MyThread extends Thread{
    @Override
    public void run(){
        for (int i = 1; i <= 100; i++){
            System.out.println(i);
            try{
                Thread.sleep(2000);
            } catch (InterruptedException e){
                System.out.println(e.getMessage());
            }
        }
    }

    public static void main(String[] args) {
        MyThread mT = new MyThread();

        System.out.println(mT.getState());
        mT.start();
        System.out.println(mT.getState());
    }
}
