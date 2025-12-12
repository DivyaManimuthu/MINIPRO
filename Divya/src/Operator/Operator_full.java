package Operator;

public class Operator_full {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=10,b=5;
		//1.Arithmetic operator
		System.out.println("Aritemetic operator");
		System.out.println("a+b="+(a+b));
		System.out.println("a-b="+(a-b));
		System.out.println("a*b="+(a*b));
		System.out.println("a/b="+(a/b));
		System.out.println("a%b="+(a%b));


		//2.Relational operator
		System.out.println("\nRelational operator");
		System.out.println("a==b:"+(a==b));
		System.out.println("a!=b:"+(a!=b));
		System.out.println("a>b:"+(a>b));
		System.out.println("a<b:"+(a<b));
		System.out.println("a>=b:"+(a>=b));
		System.out.println("a<=b:"+(a<=b));
		
		//3.Logical operator
		boolean x =true,y=false;
		System.out.println("\nLogical operator");
		System.out.println("x&&y="+(x&&y));
		System.out.println("x||y="+(x||y));
		System.out.println("!x="+(!x));
		
		//4.Bitwise operator
		System.out.println("\nBitwise operator");
		System.out.println("a&b="+(a&b));
		System.out.println("a|b="+(a|b));
		System.out.println("a^b="+(a^b));
		System.out.println("-a="+(-a));
		System.out.println("a<<b="+(a<<b));
		System.out.println("a>>="+(a>>b));
		
		//5.Assignment operator
		int c=15;
		System.out.println("Assignment operator");
		System.out.println("c+=5"+c);
		System.out.println("c-=4"+c);
		System.out.println("c*=3"+c);
		System.out.println("c/="+c);
		System.out.println("c%="+c);
		
		//6.Unary operator
		System.out.println("\nUnary oerator");
		int d=10,e=-5;
		//System.out.println("+a=" +d);
		//System.out.println("-b=" +e);
		System.out.println("++a="+(++d));
		System.out.println("++a"+(d++));
		System.out.println("--b="+(--e));
		System.out.println("--b="+(e--));
		
		//7.Ternary operator
		System.out.println("\nTernary opeator");
		String result=(a>b)?"a is greater":"b is greater";
		System.out.println("Result="+result);
		

		

		
		
		

	}

}
