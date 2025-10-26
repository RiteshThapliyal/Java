public class Java_2D_Array {
    public static void main(String[] args) {

        // creating a 2D Array
        int[][] userIntArray = {{1,2,3,4}, {5,6,7}};

        // accessing the elements of array
        System.out.println(userIntArray[0][2]);
        System.out.println(userIntArray[1][1]);

        // change elements value
        System.out.println("Before change: " + userIntArray[1][2]);
        userIntArray[1][2] = 5;
        System.out.println("After change: " + userIntArray[1][2]);

        System.out.println();

        // access elements using loop
        System.out.println("Elements of Array");
        for (int i = 0; i < userIntArray.length; i++){
            for (int j = 0; j < userIntArray[i].length; j++){
                System.out.print(userIntArray[i][j] + " ");
            }
            System.out.println();
        }
    }
}
