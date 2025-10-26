package OOPs.Project_Smart_School_Management_System;


import java.util.Scanner;

public class SmartSchoolManagementSystem {
    public static void main(String[] args) {
        Scanner client = new Scanner(System.in);
        School_Intoduction rps = new School_Intoduction();
        Admin head = new Admin();
        TeacherRegistration teacherDetail = new TeacherRegistration();

        rps.schoolIntoduction();

        // Taking input from a client for "query for Applying as a Teacher" or "Join as a Student"
        // Before all the content is coming from class - " School_Introduction "

        int clientInput = client.nextInt();
        client.nextLine();

        switch (clientInput){
            case 1:
                System.out.println("Passed 1");
                System.out.println("\n📌 Apply as a Teacher");
                System.out.println("Note: Apply only if there is a vacancy in a specific subject.\n");
                System.out.print("Enter your Subject Preference: ");
                String applyingForSubject = client.nextLine();

                // checking for the entered subject teacher is required from class Admin
                if (head.joiningAsTeacher(applyingForSubject)){
                    System.out.printf("We currently have an opening for a %s faculty position. You’re invited to join our school community!", applyingForSubject);
                    System.out.println("\n\nPlease fill in the following details to proceed with your application.");
                    System.out.println("(Note: Ensure that all information entered is accurate and valid.)");

                    teacherDetail.collectTeacherInput();
                    System.out.println("Successfully Entered All the Required Details");
                    Scanner scanner = new Scanner(System.in);

                    while (true) {
                        System.out.println("\n===== Teacher Portal =====");
                        System.out.println("1. View My Profile");
                        System.out.println("2. View Students List");
                        System.out.println("3. Check School Notices");
                        System.out.println("4. Logout / Exit");
                        System.out.print("Enter your choice: ");

                        int choice = client.nextInt();
                        scanner.nextLine(); // clear buffer

                        switch (choice) {
                            case 1:
                                teacherDetail.viewProfile(); // you’ll create this method
                                //System.out.println("Teacher details are on working condition");
                                break;

                            case 2:
                                //teacherDetail.viewStudentList(); // optional method
                                System.out.println("Student list will Update.");
                                break;

                            case 3:
                                System.out.println("Notice: Parent-Teacher meeting on Friday at 10 AM.");
                                break;

                            case 4:
                                System.out.println("Logging out. Thank you!");
                                return; // or use break + exit logic

                            default:
                                System.out.println("Invalid input. Please try again.");
                        }
                    }
                }
                else{
                    System.out.println("No vacancy for the Entered Subject");
                }
                break;

            case 2:
                System.out.println("Passed 2");
                break;

            case 3:
                System.out.println("Student login successful");
                break;

            case 4:
                System.out.println("Teacher login successful");
                break;

            case 5:
                System.out.println("Admin login successful");
                break;

            case 6:
                System.out.println("Exit successful");
                return;

            default:
                System.out.println("Entered Input is Incorrect");
        }

//        client.close();
    }
}
