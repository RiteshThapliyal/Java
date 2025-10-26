package OOPs.Inheritance.Practice3;

class Vehicle{
    String brand;

    Vehicle (String brand){
        this.brand = brand;
    }

    void start(){
        System.out.println(brand + " is starting");
    }
}

class Car extends Vehicle{
    String fuelType;

    Car (String brand, String fuelType){
        super(brand);
        this.fuelType = fuelType;
    }

    void refuel(){
        System.out.println("Refueling with " + fuelType);
    }
}

class ElectricCar extends Car{
    int batteryLevel;

    ElectricCar (String brand, String fuelType, int batteryLevel){
        super(brand, fuelType);
        this.batteryLevel = batteryLevel;
    }

    void chargeBattery(){
        System.out.println("Battery charged to " + batteryLevel + "%");
    }
}

public class VehicleInheritanceChain {
    public static void main(String[] args) {
        ElectricCar ev = new ElectricCar("Tesla", "Electric", 85);

        ev.start();
        ev.refuel();
        ev.chargeBattery();
    }
}
