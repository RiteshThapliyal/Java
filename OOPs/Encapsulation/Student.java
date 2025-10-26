package OOPs.Encapsulation;

public class Student {
    private String name;
    private int rollNumber;
    private int marks;

    Student(String name, int rollNumber, int marks){
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    public String getName(){
        return name;
    }

    public int getRollNumber(){
        return rollNumber;
    }

    public int getMarks(){
        return marks;
    }

    public void setMarks(int mark){
        if (mark > 0 && mark < 100){
            marks = mark;
        }
        else{
            System.out.println("Invalid marks entered!");
        }
    }

    public boolean isPassed(){
        if (marks >= 33){
            return true;
        }
        else{
            return false;
        }
    }

    // main class
    public static void main(String[] args) {
        Student s1 = new Student("Ritesh", 101, 92);
        System.out.println("Marks: " + s1.getMarks());

        s1.setMarks(101);

        System.out.println("Passed: " + s1.isPassed());
    }
}
