/*
Java does not support " Pass by Reference "
Java only support " Pass by Value "

Why it support only pass by value not pass by reference ?

It is because java is more inclined to security and
java developers do not want that java fail in security
due to pass by reference.
Reason is if java allows pass by reference then attackers uses
address to trap the system and fails the security,
therefore java only support pass by value.
*/


package OOPs;

// Pass by Value for Primitive Data Type

//public class Argument_Passing_In_Java {
//    public static void change(int x, int y){
//        int c = x;
//        x = y;
//        y = c;
//        System.out.println(x);  // ---------> Value of X is changed
//        System.out.println(y);  // ---------> Value of Y is changed
//    }
//    public static void main(String[] args) {
//        int x = 10;
//        int y = 5;
//        System.out.println("Before Change: " + x);
//        System.out.println("Before Change: " + y);
//        change(x, y);
//        System.out.println("After Change: " + x);  // --------> but does not reflect to main function
//        System.out.println("After Change: " + y);
//    }
//}


// Pass by Value for Non Primitive Data Type

import java.util.ArrayList;

public class Argument_Passing_In_Java{
    public static ArrayList<Integer> passByReference(ArrayList<Integer> num){
        num = new ArrayList<>();  // -----> after creating new object it point to different address
        // and main function point the different address therefore now change in this function does not reflect
        // to main function
        num.add(6);
        num.add(8);
        return num;
    }

    public static void main(String[] args) {
        ArrayList<Integer> arrList = new ArrayList<>();

        arrList.add(2);
        arrList.add(4);
        System.out.println(arrList);
        passByReference(arrList);
        System.out.println(arrList);
    }
}
