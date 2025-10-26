package DSA.Sorting;

public class Insertion_Sort {
    public static void main(String[] args) {
        int[] arr = { 64, 34, 25, 12, 22, 11, 90 };

        for (int i = 1; i < arr.length; i++){
            int store = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > store){
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j+1] = store;
        }

        for (int num : arr){
            System.out.print(num + " ");
        }
    }
}
