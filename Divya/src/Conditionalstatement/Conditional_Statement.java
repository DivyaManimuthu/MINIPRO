package Conditionalstatement;

import java.util.Scanner;

public class Conditional_Statement {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		// TODO Auto-generated method stub
        //if statement
		int age=20;
		if(age>=18) {
			System.out.println("Age is vaild"+age);	
		}
		// if-else statement
		System.out.println("Enter a number");
		int num =sc.nextInt();
		if(num %2==0) {
			System.out.println("Even number");
		}
		else {
			System.out.println("Odd number");
		}
		//else if statement
		int mark=75;
		if(mark>=90) {
			System.out.println("A grade");
		}
		else if(mark>=75) {
			System.out.println("B grade");
		}
		else {
			System.out.println("C grade");
		}
		//Nested Statement
		int a=25;
		boolean hasid=true;
		if(a>=18) {
			if(hasid) {
				System.out.println("you can vote");
			}
		}
		else {
			System.out.println("can't be vote");
		}
		
		
	}

}
