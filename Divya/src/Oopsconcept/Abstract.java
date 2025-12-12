package Oopsconcept;

abstract class ele{
	int a =10;
	abstract void meth();
	abstract void meth2();
	void me() {
		System.out.println("Normal");
	}
}
abstract class Animal{
	abstract void sound(); 
		void eat() {
			System.out.println("This is animal food");
		}
}
	class Dog extends Animal{
	     void sound() { 
	        System.out.println("Dog barks");
	    	 }
	     }

  public class Abstract{
	public static void main(String[] agrs) {
		Animal a = new Dog();
		a.sound();
		a.eat();
	}
	}
		


