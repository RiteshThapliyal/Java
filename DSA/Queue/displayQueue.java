// PRINT THE QUEUE WITHOUT USING ANY FUNCTION

package DSA.Queue;

import java.util.ArrayDeque;
import java.util.Queue;

public class displayQueue {
    public static void main(String[] args) {
        Queue<Integer> q = new ArrayDeque<>();
        Queue<Integer> store = new ArrayDeque<>();

        q.add(12);
        q.add(24);
        q.add(36);
        q.add(48);
        q.add(60);

        while (!q.isEmpty()){
            System.out.print(q.peek() + " ");
            store.add(q.remove());
        }

        while (!store.isEmpty()){
            q.add(store.remove());
        }
    }
}
