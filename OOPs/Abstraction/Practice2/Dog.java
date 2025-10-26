package OOPs.Abstraction.Practice2;

class Dog extends Animal{
    Dog(String name){
        super(name);
    }

    @Override
    public void makeSound(){
        System.out.println(name + " is barking.");
    }

    public static void main(String[] args) {
        Dog pet = new Dog("Tommy");

        pet.eat();
        pet.makeSound();
    }
}
