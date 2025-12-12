package Method;

public class Method_2 {
	String name2()
	{
		String fname ="Divya";
		String name ="Dharshini";
		return fname+name;
	}
	public static void main(String args[]) {
		Method_2 j=new Method_2();
		String f=j.name2();
		System.out.println("With return no parameter");
		System.out.println(f);
		System.out.println(j.name2());
	}
}
