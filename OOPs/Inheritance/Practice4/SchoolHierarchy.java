package OOPs.Inheritance.Practice4;

class Person{
    String name;

    Person (String name){
        this.name = name;
    }

    void introduce(){
        System.out.println("Hi, i am " + name);
    }
}

class Student extends Person{
    int grade;

    Student (String name, int grade){
        super(name);
        this.grade = grade;
    }

    void study(){
        System.out.println(name + " is studying in grade " + grade);
    }
}

class Teacher extends Person{
    String subject;

    Teacher (String name, String subject){
        super(name);
        this.subject = subject;
    }

    void teach(){
        System.out.println(name + " is teaching subject " + subject);
    }
}

public class SchoolHierarchy {
    public static void main(String[] args) {
        Student vidyarthi = new Student("Ritesh", 8);
        Teacher master = new Teacher("Pramila", "Maths");

        vidyarthi.introduce();
        vidyarthi.study();

        master.introduce();
        master.teach();
    }
}
