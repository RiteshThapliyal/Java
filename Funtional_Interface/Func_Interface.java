package Funtional_Interface;

@FunctionalInterface
interface School {
    void Bus();
}

public class Func_Interface {
    public static void main(String[] args) {
//        School school = new School() {
//            @Override
//            public void Bus() {
//                System.out.println("School Have ten bus.");
//            }
//        };

//       ---------->   enhance using lambda expression for interface implementation

        School school = () -> System.out.println("School have ten bus.");

        school.Bus();
    }
}
