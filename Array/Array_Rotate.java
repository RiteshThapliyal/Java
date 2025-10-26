package Array;

// example

// 1 2 3 4 5 6 7 --> 7 6 5 4 3 2 1

public class Array_Rotate {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,7};

        for (int i = 0, j = arr.length - 1; i < (arr.length)/2 ; i++) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            j --;
        }

        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}
