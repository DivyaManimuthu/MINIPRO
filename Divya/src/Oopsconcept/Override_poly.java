//overriding
package Oopsconcept;

class Animal_2{
    String name = "animal";

    public void sound() {
        System.out.println("Animal make sound");
    }
}

class Dog_1 extends Animal_2{
    String name = "dog";

    public void sound() {
        super.sound();
        System.out.println("Dog barks");
    }

    void printinfo() {
        System.out.println("Parent name: " + super.name); 
        super.sound();
        System.out.println("Child name: " + name);
        sound();
    }
}

public class Override_poly {
    public static void main(String[] args) {

        Dog_1 dog = new Dog_1();
        dog.sound();
        dog.printinfo();
    }
}
