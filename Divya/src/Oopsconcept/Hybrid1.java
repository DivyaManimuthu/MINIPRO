package Oopsconcept;
interface A1{
	void showA();
}
interface B1{
	void showB();
}
class C implements A1,B1{
	public void showA() {
		System.out.println("This is a");
	}
	
	public void showB() {
		System.out.println("This is B");
	}
	 public void showC() {
		System.out.println("This is c");
	}
}
class D extends C{
	void showD() {
		System.out.println("This is D");
	}
}
public class Hybrid1 {
	public static void main(String args[]) {
		D obj=new D();
		obj.showA();
		obj.showB();
		obj.showC();
		obj.showD();
	}

}


