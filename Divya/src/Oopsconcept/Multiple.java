package Oopsconcept;
interface Vechicle{
	void start();
	abstract void new1();
	default void normal() {
		System.out.println("Default");
	}
	static void new3() {
		System.out.println("Static Method");
	}
}

class Car implements Vechicle{
	public void start() {
		System.out.println("Car is staring");
	}
	public void new1() {
}
}
public class Multiple {
	public static void main(String args[]) {
		Vechicle v=new Car();
		v.start();
	
		Car c =new Car();
		c.start();
		Vechicle.new3();
		v.normal();
	}

}
