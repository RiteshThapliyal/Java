package OOPs.Abstraction.Practice5;

interface WifiConnectable{
    void connectToWifi(String network);
}

interface VoiceControllable{
    void acceptVoiceCommand(String command);
}

abstract class SmartDevice{
    String brand;

    SmartDevice(String brand){
        this.brand = brand;
    }

    void turnOn(){
        System.out.println(brand + " is turning on.");
    }

    void turnOff(){
        System.out.println(brand + " is turning off.");
    }

    abstract void performSmartFunction();
}

class SmartLight extends SmartDevice implements WifiConnectable, VoiceControllable {
    SmartLight(String brand) {
        super(brand);
    }

    @Override
    public void performSmartFunction(){
        System.out.println(brand + " is changing light color.");
    }

    @Override
    public void connectToWifi(String network){
        System.out.println(brand + " connected to WiFi: " + network);
    }

    @Override
    public void acceptVoiceCommand(String command){
        System.out.println(brand + " received command: " + command);
    }
}

public class realWorldProject2 {
    public static void main(String[] args) {
        SmartLight user = new SmartLight("Phillips");

        user.turnOn();
        user.connectToWifi("Ritesh_Home");
        user.acceptVoiceCommand("Dim Lights");
        user.performSmartFunction();
        user.turnOff();
    }
}
