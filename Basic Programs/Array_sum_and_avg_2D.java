public class Array_sum_and_avg_2D {
    public static void main(String[] args) {
        int[][] intArray = {{1,2,3}, {4,5,6}};

        int sum = 0, count = 0;
        double avg = 0;
        for (int i = 0; i < intArray.length; i++){
            for (int j = 0; j < intArray[i].length; j++){
                sum += intArray[i][j];
                count ++;
            }
        }

        System.out.println("Sum of 2D array Elements: " + sum);

        avg = (double) sum / count;
        System.out.println("Average of 2D array Elements: " + avg);
    }
}
