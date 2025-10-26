package MultiThreading.LevelUp;

class SharedObj {
    private int sharedValue;

    public void setSharedObj (int num) {
        sharedValue = num;
    }

    public int getSharedObj () {
        return sharedValue;
    }
}

class Producer extends Thread {
    SharedObj s;
    public Producer(SharedObj s) {
        this.s = s;
    }

    public void run() {

    }
}

class Consumer extends Thread {
    SharedObj s;
    public Consumer (SharedObj s) {
        this.s = s;
    }

    public void run(){

    }
}

public class ProdConsProb {
    public static void main(String[] args) throws InterruptedException {
        SharedObj so = new SharedObj();
        Producer p = new Producer(so);
        Consumer c = new Consumer(so);
    }
}
