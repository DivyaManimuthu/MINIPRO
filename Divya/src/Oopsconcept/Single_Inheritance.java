package Oopsconcept;
class salary{
	void Amount() {
		System.out.println("your salary amount is 50000");
	}
}
	class employee extends salary{
		void instantdue() {
			System.out.println("your special bonous is 10000");
		}
	}

public class Single_Inheritance {
	public static void main(String agrs[]) {
		employee emp=new employee();
		emp.Amount();
		emp.instantdue();
	}

}
