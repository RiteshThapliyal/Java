package OOPs.Abstraction.practice1;

class Bike extends Vehicle {


        Bike (String brand){
            super(brand);
        }

        @Override
        void start(){
            System.out.println(brand + " is starting...!!");
        }

    public static void main(String[] args) {
        Bike rider = new Bike("KTM");
        rider.start();
        rider.stop();
    }

}
