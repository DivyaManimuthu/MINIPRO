package Conditionalstatement;

import java.util.Scanner;

public class Switch1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Switch Statement
		Scanner sc=new Scanner(System.in);
				System.out.println("Enter a book name");
				String lang=sc.nextLine();
				switch(lang) {
					case "c" :
					    System.out.println("Guidio van rassam");
					break;
					case "Python":
						System.out.println("Dennis ritchie");
						break;
					case "Java":
						System.out.println("James ");
						break;
				    default:
				    	System.out.println("others");
				}
	}

}
