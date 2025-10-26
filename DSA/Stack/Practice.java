package DSA.Stack;

public class Practice {

     public static class Stack{
         int[] stackArray = new int[5];
         private int front = 0, rare = 0;

         void push(int data){
             stackArray[rare] = data;
             rare += 1;
         }

         int pop(){
             int store = front;
             front += 1;
             return store;
         }

         int peek(){
             return stackArray[rare - 1];
         }

         void display(){
             for (int i = front; i < rare; i++){
                 System.out.print(stackArray[i] + " ");
             }
             System.out.println();
         }
     }

    public static void main(String[] args){
        Stack userStack = new Stack();

        userStack.push(34);
        userStack.push(23);
        userStack.push(12);
        userStack.push(67);
        userStack.push(49);

        userStack.display();

        userStack.pop();
        userStack.pop();
        userStack.pop();

        userStack.display();

        System.out.println(userStack.peek());

        int[] arr = {};
        arr = new int[]{1, 2, 3, 4, 5};
        for (int i = 0; i < 5; i++) {
            System.out.println(arr[i]);
        }
    }
}
