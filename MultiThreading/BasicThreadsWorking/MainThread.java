package MultiThreading.BasicThreadsWorking;

public class MainThread {
    public static void main(String[] args) {
        FirstThread ft = new FirstThread();
        SecondThread st = new SecondThread();

        AnotherThread1 at1 = new AnotherThread1();
        AnotherThread2 at2 = new AnotherThread2();

        // Note: Runnable Interface directly do not have
        // start() function, so we have to use the Thread class
        // object to pass Runnable Interface object for starting thread

        Thread t1 = new Thread(at1);
        Thread t2 = new Thread(at2);

        ft.start();
        st.start();

        t1.start();
        t2.start();
    }
}
