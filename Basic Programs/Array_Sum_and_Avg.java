public class Array_Sum_and_Avg {
    public static void main(String[] args) {
        int[] intArray = {1, 2, 3, 4, 5};

        int sum = 0, avg = 0;
        for (int i : intArray){
            sum += i;
        }
        System.out.println("Sum of Array Elements: " + sum);

        avg = sum / intArray.length;

        System.out.println("Average of Array Elements: " + avg);
    }
}
