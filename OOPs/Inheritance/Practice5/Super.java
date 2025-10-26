package OOPs.Inheritance.Practice5;

class Parent {
    String role = "Parent";

    Parent(String msg) {
        System.out.println("Parent says: " + msg);
    }

    void greet() {
        System.out.println("Hello from Parent");
    }
}

class Child extends Parent {
    String role = "Child";

    Child() {
        super("Hello from Child");
        System.out.println("Child constructor called.");
    }

    @Override
    void greet() {
        super.greet(); // calls parent’s greet()
        System.out.println("Hello from Child");
    }

    void printRoles() {
        System.out.println("Child role: " + role);
        System.out.println("Parent role: " + super.role);
    }
}

public class Super {
    public static void main(String[] args) {
        Child bacha = new Child();

        bacha.greet();
        bacha.printRoles();
    }
}
