package DSA.Queue;

import java.sql.SQLOutput;
import java.util.ArrayDeque;
import java.util.Queue;

public class Introduction {
    public static void main(String[] args) {
        Queue<Integer> q = new ArrayDeque<>();

        // .add() -> IS USED TO INSERT ELEMENT IN THE QUEUE
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);

        // .remove() -> IS USED TO REMOVE OR POP ELEMENT FROM THE QUEUE
        q.remove();
        q.remove();
        q.remove();

        // .peek() -> IS USED TO PRINT THE FIRST ELEMENT OF THE QUEUE
        System.out.println(q.peek());

        // SOME MORE FUNCTIONS ARE - isEmpty()   size()
    }
}
