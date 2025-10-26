import java.util.Scanner;

public class Array_2D_Element_Search {
    public static void main(String[] args) {
        Scanner userInput = new Scanner(System.in);

        System.out.print("Input the Element you want to search: ");
        int userInt = userInput.nextInt();

        int[][] intArray = {{1,2,3}, {4,5,6}};

        int count = 0;
        for (int i = 0; i < intArray.length; i++){
            for (int j = 0; j < intArray[i].length; j++){
                if (userInt == intArray[i][j]){
                    count = 1;
                    break;
                }
            }
        }
        if (count == 1){
            System.out.println("Element Found");
        }
        else {
            System.out.println("Element not Found");
        }
    }
}
