package Method;

public class Method_3 {
	void meth3(String fname,String name) {
		System.out.println(fname+name);
	}
	public static void main(String agrs[]) {
		Method_3 obj=new Method_3();
		obj.meth3("Divya","Dharshini");
		Method_3 n= new Method_3();
		n.meth3("Jeya","sri");
		Method_3 g= new Method_3();
		g.meth3(null,null);
		
	}

}
