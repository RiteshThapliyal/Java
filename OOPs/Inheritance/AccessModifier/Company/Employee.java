package OOPs.Inheritance.AccessModifier.Company;

public class Employee {
    public String name = "Ritesh";         // public
    protected int age = 25;                // protected
    String department = "IT";              // default
    private double salary = 50000.0;       // private

    public void showName() {
        System.out.println("Employee Name: " + name);
    }

    protected void showAge() {
        System.out.println("Age: " + age);
    }

    void showDepartment() {
        System.out.println("Department: " + department);
    }

    private void showSalary() {
        System.out.println("Salary: ₹" + salary);
    }

    public void tryAccessSalary() {
        showSalary(); // allowed inside the same class
    }
}
