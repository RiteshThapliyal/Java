package DSA.ArrayList;

import java.util.ArrayList;

public class reverseTheArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> numeric = new ArrayList<>();

        numeric.add(1);
        numeric.add(2);
        numeric.add(3);
        numeric.add(4);
        numeric.add(5);
        numeric.add(6);

        System.out.println("Original ArrayList");
        System.out.print(numeric);

        System.out.println();
        System.out.println();

        // reverse the ArrayList
        int left = 0;
        int right = numeric.size() - 1;

        while(left < right){
            Integer temp = numeric.get(left);
            numeric.set(left, numeric.get(right));
            numeric.set(right, temp);
            left ++;
            right --;
        }

        System.out.println("Reversed ArrayList");
        System.out.println(numeric);
    }
}
