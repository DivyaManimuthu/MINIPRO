//overloading
package Oopsconcept;

class poly{
	void display() {
		System.out.println("simple function");
	}
	void display(int a) {
		System.out.println(a);
	}
	void display(int a,int b) {
		if(a<b) {
			System.out.println(a);
		}
		else {
			System.out.println(b);
		}
	}
}
public class Polymorphism {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Method Overloading");
		poly p=new poly();
		p.display();
		p.display(1);
		p.display(2);
	}

}
