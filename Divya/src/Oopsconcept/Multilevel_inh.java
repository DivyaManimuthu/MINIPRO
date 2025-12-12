package Oopsconcept;
class animal_a{
	void eat() {
		System.out.println("Animal is eating now");
	}
}
class Cat1 extends animal_a{
	void meow() {
		System.out.println("cat is meow");
	}
}
class puppy extends animal_a{
	void weep() {
		System.out.println("Pupping is weeping");
	}
}
public class Multilevel_inh{
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		puppy p=new puppy();
		p.eat();
		//p.meow();
		p.weep();
	}

}
