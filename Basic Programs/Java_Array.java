public class Java_Array {
    public static void main(String[] args) {

        // initialize array of integer
        int[] userArrayOfInteger = {1, 2, 3, 4, 5};

        // array indexing
        System.out.println(userArrayOfInteger[0]);

        // initialize array of strings

        String[] userArrayOfString = {"Ritesh", "Niraj", "Ronit", "Ashish", "Utkarsh"};

        System.out.println(userArrayOfString[2]);

        // .length method to find the length of the array
        System.out.println(userArrayOfString.length);
        System.out.println(userArrayOfInteger.length);

        // accessing array of elements using loop

        for (int i = 0; i < userArrayOfString.length; i++)
        {
            System.out.println(userArrayOfString[i]);
        }

        // accessing the array using for each loop
        for (int i : userArrayOfInteger){
            System.out.println(i);
        }

        for (String s : userArrayOfString) {
            System.out.println(s);
        }
    }
}
