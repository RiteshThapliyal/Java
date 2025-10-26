package Collections;

import java.util.ArrayList;
import java.util.List;

class Car {
    String brand;
    Car (String brand) {
        this.brand = brand;
    }
}

public class ListInterface {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();

        // adding elements to list
        list.add("Ritesh");
        list.add("Ronit");
        list.add("Niraj");
        list.add("Priyanshu");
        list.add("Ashish");

        // accessing element by index
        System.out.println(list.get(0));
        System.out.println(list.get(2));

        // print whole list
        for (String l : list) {
            System.out.print(l + " ");
        }

        System.out.println();

        // creating objects of car class
        Car car1 = new Car("BMW");
        Car car2 = new Car("Mahindra");

        List<Car> carList = new ArrayList<>();
        carList.add(car1);
        carList.add(car2);

        // printing cars
        for (Car car : carList) {
            System.out.print(car.brand + " ");
        }
    }
}