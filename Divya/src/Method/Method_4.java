package Method;

public class Method_4 {
	public String meth (String fname,String name) {
	return fname+name;
	}
	public static void main(String args[]) {
		Method_4 g=new Method_4();
		String result =g.meth("Divya","Dharshini");
		System.out.println(result);
		 Method_4 g1=new Method_4();
		 System.out.println(g1.meth("M.","Ramya"));
	}

}
