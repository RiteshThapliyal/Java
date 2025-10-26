package OOPs.Polymorphism;

class Transport{
    public void travel(){
        System.out.println("Let's Travel with Different Transport Ways.");
    }
}

class Car extends Transport{
    @Override
    public void travel(){
        System.out.println("Let's Travel via Car.");
    }

    public void travel(String destination){
        System.out.printf("Let's Travel to %s via Car", destination);
    }

    public void travel(String destination, int speed){
        System.out.printf("Let's Travel to %s via Car with speed %d", destination, speed);
    }
}

class Bike extends Transport{
    @Override
    public void travel(){
        System.out.println("Let's Travel via Bike.");
    }
}

class Train extends Transport{
    @Override
    public void travel(){
        System.out.println("Let's Travel via Train.");
    }
}



public class TourAndTravel {
    public static void main(String[] args) {
        Car myCar = new Car();
        Bike myBike = new Bike();
        Train myTrain = new Train();

        myCar.travel();
        myBike.travel();
        myTrain.travel();

        myCar.travel("Uttarakhand");
        myCar.travel("Srinagar Garhwal", 80);
    }
}
