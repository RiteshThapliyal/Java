package DSA.ArrayList;

import java.util.ArrayList;
import java.util.Arrays;

public class IntoductionOfArrayList {
    public static void main(String[] args) {
        // wrapper clases : These are the type of classes which wrap the primitive datatypes
//        as an object.

//        Example:
        Float f = 5f;
        System.out.println(f);

        Integer i = 5;
        System.out.println(i);

//        This above part can also be written as:
        Float f1 = Float.valueOf(5);
        System.out.println(f1);

        Integer i1 = Integer.valueOf(5);
        System.out.println(i1);



//        ArrayList
        // creating the ArrayList

        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Boolean> list1 = new ArrayList<>();
        // only what you need to change is the Parameter.

        // add elements to ArrayList
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);

        // get an element at any Index
        System.out.print("By using Index, Accessing the Element: " + list.get(3));
        // object.get() - method is used to access element - providing Index.

        System.out.println();

        // print the ArrayList using loop
        System.out.println("Elements of ArrayList");
        for(int al : list){
            System.out.print(al + " ");
        }

        System.out.println();

        // print the ArrayList Directly
        System.out.println(list);

        // adding elements at some index i
        list.add(2, 10);
        System.out.println(list);

        // modifying elements at index i
        list.set(2, 5);
        System.out.println(list);
        // object.set() - method is used to modify element at given index

        // removing an element at index i
        list.remove(2);
        System.out.println(list);
        // object.remove() - method is used to remove an element at given index

        // remove an element from ArrayList
        list.remove(Integer.valueOf(4));
        System.out.println(list);
        // Integer.valueOf() is used to target the element.

        // checking if an element exists
        System.out.println(list.contains(Integer.valueOf(1)));
        // object.contains() - method is used to check the element

        // without passing the parameter, you can pass anything in the ArrayList
        ArrayList map = new ArrayList();
        map.add("ritesh");
        map.add(19);
        map.add(true);
        System.out.println(map);
    }
}
