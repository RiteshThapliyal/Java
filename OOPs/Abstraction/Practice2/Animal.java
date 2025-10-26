package OOPs.Abstraction.Practice2;

abstract class Animal {
    String name;

    Animal(String name){
        this.name = name;
    }

    abstract void makeSound();

    public void eat(){
        System.out.println(name + " is eating.");
    }
}
