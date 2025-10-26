package OOPs.Project_Smart_School_Management_System;

import java.util.Scanner;

public class TeacherRegistration extends Teacher{
    Scanner teacherInput = new Scanner(System.in);

//    TeacherRegistration (String name, int age, String gender, String subject, int phoneNumber, String password){
//        super(name, age, gender, subject, phoneNumber, password);
//    }

    public void collectTeacherInput(){
        System.out.print("Enter Full Name: ");
        String teacherName = teacherInput.nextLine();
        setName(teacherName);

        System.out.print("Enter Age: ");
        int teacherAge = teacherInput.nextInt();
        setAge(teacherAge);

        System.out.print("Enter Phone Number: ");
        int teacherNumber = teacherInput.nextInt();
        setPhoneNumber(teacherNumber);

        teacherInput.nextLine();   // clear buffer

        System.out.print("Enter Gender (Male/Female): ");
        String teacherGender = teacherInput.nextLine();
        setGender(teacherGender);

        System.out.print("Enter Your Subject: ");
        String teacherSubject = teacherInput.nextLine();
        setSubject(teacherSubject);

        System.out.print("Set Your Password: ");
        String teacherPassword = teacherInput.nextLine();
        setPassword(teacherPassword);
    }

    public void viewProfile() {
        System.out.println("\n----- Teacher Profile -----");
        System.out.println("Name: " + getName());
        System.out.println("Gender: " + getGender());
        System.out.println("Age: " + getAge());
        System.out.println("Phone: " + getPhoneNumber());
        System.out.println("Subject: " + getSubject());
        System.out.println("Password: " + getPassword());
    }
}
