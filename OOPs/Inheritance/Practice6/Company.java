package OOPs.Inheritance.Practice6;

class Employee{
    String name;
    int id;

    Employee (String name, int id){
        System.out.println("Employee name is " + name);
        System.out.println("Employee ID is " + id);
    }
}

class Manager extends Employee{
    String department;

    Manager (String name, int id, String department){
        super (name, id);
        this.department = department;
        System.out.println("Manager Department is: " + department);
    }
}

public class Company {
    public static void main(String[] args) {
        Manager hr = new Manager("Ritesh", 51230446, "IT");
    }
}
