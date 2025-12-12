package Oopsconcept;

class c1{
		c1(){
			System.out.println("Constructor");
		}
		c1(int a){
			System.out.println(a);
		}
		void c2() {
			System.out.println("class2");
		}
	}
		public class Class_Object{
			public static void main(String args[]) {
				c1 p=new c1(5);
				c1 obj=new c1();
				obj.c2();
			}
		}
		
	

