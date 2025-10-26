package OOPs.Encapsulation.Student_OOPs;

//-----------------------------------------------

/*
This Following Code violates the Encapsulation Rule due to direct access to data
    FOR EDIT AND ACCESS
*/

//-----------------------------------------------
public class Use_Student {
    public static void main(String[] args) {
        Student stud_1 = new Student();

        stud_1.name = "Ritesh";
        stud_1.roll_number = 81;
        stud_1.cgpa = 8.5;

        System.out.println("Name: " + stud_1.name);
        System.out.println("Roll Number: " + stud_1.roll_number);
        System.out.println("CGPA: " + stud_1.cgpa);
    }
}
