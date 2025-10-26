// Playing with Constructor
/*

Constructor in Java
1) Special Method in Java
2) It does not have any Return Type
3) It was called explicitly, if main function does not call the constructor
4) It is used to Initialize the value

*/


package OOPs;

public class Constructor {
    String name;
    int age;

    // One of the example of constructor where it proves that constructor call by java itself
//    public Constructor(){
//        System.out.println("Hello, I am Constructor.");
//    }

    public Constructor(String name, int age){
        this.name = name;
        this.age = age;
    }

    // getter method to initialize the instance variable
//    public void setName(String name){
//        this.name = name;
//    }

    public static void main(String[] args) {
        Constructor c = new Constructor("Ritesh", 20);
//        c.setName("Ritesh");  ---------> this line is due to setter method
//        System.out.println(c.name);  -------> this line is used to see the output
    }
}
