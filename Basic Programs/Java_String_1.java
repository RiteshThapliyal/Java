// Define a class of student with some parameters like :
// name, age, house etc and use toString to print the details.

public class Java_String_1 {

    String name;
    int age;
    String house;

    public Java_String_1(String name, int age) {
        this.name = name;
        this.age = age;
//        this.house = house;
    }

    @Override
    public String toString() {
        return "Java_String_1{" +
                "name='" + name + '\'' +
                ", age=" + age +
                '}';
    }

    public static void main(String[] args) {
        Java_String_1 std1 = new Java_String_1("Ritesh", 20);
        System.out.println(std1);

        Java_String_1 std2 = new Java_String_1("Niraj", 19);
        System.out.println(std2);
    }
}
