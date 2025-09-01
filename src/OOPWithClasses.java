class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    void makeSound() {
        System.out.println(name + " makes a sound.");
    }

    void sleep() {
        System.out.println(name + " is sleeping.");
    }
}

class Dog extends Animal {


    Dog(String name) {
        super(name);
    }
    @Override
    void makeSound() {
        System.out.println(name + " barks.");
    }

    void fetch() {
        System.out.println(name + " is fetching the ball.");
    }
}

public class OOPWithClasses {
    public static void main(String[] args) {
        Animal animal = new Animal("animal");
        Dog dog = new Dog("oggy");

        animal.makeSound();
        animal.sleep();

        System.out.println();


        dog.makeSound();
        dog.sleep();
        dog.fetch();
    }
}



