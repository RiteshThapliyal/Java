package OOPs.Inheritance.Practice8;

class Person {
    private String name;
    private int age;

    public Person (String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void displayDetails () {
        System.out.print("Name: " + name + " Age: " + age);
    }
}

class Student extends Person {
    private int rollNumber;
    private String Course;

    public Student (String name, int age, int rollNumber, String Course) {
        super (name, age);
        this.rollNumber = rollNumber;
        this.Course = Course;
    }

    public void displayDetails () {
        super.displayDetails();
        System.out.println(" Roll Number: " + rollNumber + " Course: " + Course);
    }
}

class Teacher extends Person {
    private int employeeId;
    private String Subject;

    public Teacher (String name, int age, int employeeId, String Subject) {
        super(name, age);
        this.employeeId = employeeId;
        this.Subject = Subject;
    }

    public void displayDetails () {
        super.displayDetails();
        System.out.println(" Employee ID: " + employeeId + " Subject: " + Subject);
    }
}

class Staff extends Person {
    private int staffID;
    private String Department;

    public Staff (String name, int age, int staffID, String Department) {
        super(name, age);
        this.staffID = staffID;
        this.Department = Department;
    }

    public void displayDetails () {
        super.displayDetails();
        System.out.println(" Staff ID: " + staffID + " Department: " + Department);
    }
}


public class UsePerson {
    public static void main(String[] args) {
        Student s1 = new Student("Ritesh", 20, 101, "CSE");
        Teacher t1 = new Teacher("Ronit", 20, 201, "Maths");
        Staff st1 = new Staff("Niraj", 20, 301, "Administration");

        Person[] people = {s1, t1, st1};

        for (Person i : people) {
            i.displayDetails();
        }
    }
}
