package OOPs.Inheritance.Practice1;

class Animal{
    String name;

    Animal (String name){
        this.name = name;
    }

    void eat(){
        System.out.println(name + " is eating.");
    }

    void sleep(){
        System.out.println(name + " is sleeping.");
    }
}

class Bird extends Animal{

    Bird (String name){
        super(name);
    }
    void fly(){
        System.out.println(name + " is flying high.");
    }
}

class Fish extends Animal{

    Fish (String name){
        super(name);
    }
    void swim(){
        System.out.println(name + " is swimming in water.");
    }
}

public class AnimalKingdom {
    public static void main(String[] args) {
        Bird chidya = new Bird("Parrot");
        Fish machli = new Fish("Goldfish");

        chidya.eat();
        chidya.fly();
        machli.swim();
        machli.sleep();
    }
}
