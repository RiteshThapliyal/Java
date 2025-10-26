package OOPs.Abstraction.Practice3;

interface Vehicles {
    void start();
}

class Car implements Vehicles{
    @Override
    public void start(){
        System.out.println("Vehicle is Started");
    }
}

public class Vehicle{
    public static void main(String[] args) {
        Car personalVehicle = new Car();
        personalVehicle.start();
    }
}
