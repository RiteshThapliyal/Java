public class Array_sum_of_digonal_2D {
    public static void main(String[] args) {
        int[][] intArray = {{1,2,3}, {4,5,6}, {7,8,9}};

        int sum = 0;
        for (int i = 0; i < intArray.length; i++){
            for (int j = 0; j < intArray[i].length; j++){
                if (i == j){
                    sum += intArray[i][j];
                }
            }
        }
        System.out.println("Sum of Digonal Element: " + sum);
    }
}
