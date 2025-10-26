package OOPs.Abstraction.Practice4;

interface WifiConnectable{
    void connectToWifi(String networkName);
}

abstract class Device{
    String brand;

    Device (String brand){
        this.brand = brand;
    }

    void powerOn(){
        System.out.println(brand + "is powered on.");
    }

    abstract void performTask();
}

class SmartPhone extends Device implements WifiConnectable{

    SmartPhone (String brand){
        super(brand);
    }

    @Override
    void performTask(){
        System.out.println(brand + "is making a video call.");
    }

    @Override
    public void connectToWifi(String networkName){
        System.out.println(brand + " connected to Wifi: " + networkName);
    }


}

public class RealWorldProject {
    public static void main(String[] args) {
        SmartPhone device = new SmartPhone("Samsung");
        device.powerOn();
        device.connectToWifi("Ritesh_Network");
        device.performTask();
    }
}
