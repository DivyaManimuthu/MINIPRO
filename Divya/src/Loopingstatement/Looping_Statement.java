package Loopingstatement;

public class Looping_Statement {
	public static void main(String[] args) {
		//for loop
		for(int i=0;i>=5;i++) {
			System.out.println(i);
		}
		//while loop
		int j=0;
		while(j<=6)
		{
			System.out.println(j);
			j++;
		}
		//do while loop
		int count=1;
		do {
			System.out.println("Count:"+count);
			count++;
		}while(count<=5);
		System.out.println("loop is finished");
	}
	

}
