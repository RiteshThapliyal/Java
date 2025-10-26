package OOPs.Inheritance;

public class PersonTest {
    public static void main(String[] args) {
        Person person1= new Person("Ritesh", 20);
        Person person2 = new Person("Niraj", 20);

        if (person1.equals(person2)){
            System.out.println("Matched");
        }
        else {
            System.out.println("Not Matched");
        }
    }
}
