package OOPs.Project_Smart_School_Management_System;

public class Teacher {
    private String name;
    private int age;
    private String gender;
    private String subject;
    private int phoneNumber;
    private String password;

    // constructor
//    Teacher (String name, int age, String gender, String subject, int phoneNumber, String password){
//        this.name = name;
//        this.age = age;
//        this.gender = gender;
//        this.subject = subject;
//        this.phoneNumber = phoneNumber;
//        this.password = password;
//    }

    // Getter
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getSubject() {
        return subject;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public String getPassword() {
        return password;
    }

    // Setter

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
//        if (gender.equalsIgnoreCase("Male") && age >= 24){
//            this.age = age;
//        }
//        else if (gender.equalsIgnoreCase("Female") && age >= 22){
//            this.age = age;
//        }
//        else{
//            System.out.println("\n❌ Sorry, you do not meet the minimum age criteria for applying.");
//        }

        this.age = age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
