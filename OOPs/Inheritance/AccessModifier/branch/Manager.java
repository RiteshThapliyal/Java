package OOPs.Inheritance.AccessModifier.branch;

import OOPs.Inheritance.AccessModifier.Company.Employee;

public class Manager extends Employee {
    public void accessInheritedMembers() {
        System.out.println("Accessing from Manager subclass in different package:");

        System.out.println("Name (public): " + name);        // ✅ allowed
        System.out.println("Age (protected): " + age);       // ✅ allowed
        // System.out.println("Department: " + department);  // ❌ default - not accessible
        // System.out.println("Salary: " + salary);          // ❌ private - not accessible

        showName();     // ✅ public
        showAge();      // ✅ protected
        // showDepartment(); // ❌ default
        // showSalary();     // ❌ private
    }
}
