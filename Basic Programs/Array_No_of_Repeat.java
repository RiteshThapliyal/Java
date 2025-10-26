public class Array_No_of_Repeat {
    public static void main(String[] args) {
        int[] intArray = {1, 3, 6, 2, 1, 9, 6, 2};

        int count;
        for (int i = 0; i < intArray.length; i++){
            count = 0;
            for (int j = i + 1; j < intArray.length; j++){
                if (intArray[i] == intArray[j]){
                    // this line is to check the output
//                    System.out.println("Element repeat: " + intArray[i]);
                    count ++;
                }
            }
            if(count >= 1){
                System.out.println(intArray[i]);
            }
        }
    }
}
