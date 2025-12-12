package Oopsconcept;
class Animal21{
	void eat() {
		System.out.println("Animal is eating");
	}
}
class dog21 extends Animal21{
	void bark() {
		System.out.println("Dog is barking");
	}
}
class cat21 extends Animal21{
	void meow() {
		System.out.println("Cat is meow");
	}

	
}
public class Hierarchical_inh {
      public static void main(String args[]) {
    	  cat21 c=new cat21();
    	  c.eat();
    	 // c.bark();
    	  c.meow();
    	  
      }
}
