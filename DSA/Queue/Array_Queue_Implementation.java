package DSA.Queue;

public class Array_Queue_Implementation {
    public static class Queue{
        int[] queueArray = new int[10];
        int left = 0;
        int right = 0;

        void add(int data){
            if (right == queueArray.length - 1){
                System.out.println("Queue is full");
                return;
            }
            queueArray[right] = data;
            right ++;
        }

        int remove(){
            if (right == 0){
                System.out.println("Queue is Empty");
                return -1;
            }
            int store = queueArray[left];
            left ++;
            return store;
        }

        int peek(){
            if (right == 0){
                System.out.println("Queue is Empty");
                return -1;
            }
            return queueArray[left];
        }

        void display(){
            for (int i = left; i < right; i++){
                System.out.print(queueArray[i] + " ");
            }
            System.out.println();
        }

        int size(){
            if (right == 0){
                return 0;
            }
            return right - left;  // + 1 pe shi output nhi aa rha hai
        }
    }
    public static void main(String[] args) {
        Queue line = new Queue();

        line.add(5);
        line.add(1);
        line.add(10);
        line.add(2);
        line.display();
        System.out.println(line.size());
        line.remove();
        line.display();
        System.out.println(line.peek());
        System.out.println(line.size());
        line.remove();
        System.out.println(line.size());
    }
}
