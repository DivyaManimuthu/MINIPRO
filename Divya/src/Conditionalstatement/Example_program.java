package Conditionalstatement;

import java.util.Scanner;

public class Example_program {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int base_salary=50000;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a leave days:");
        int leave=sc.nextInt();
        System.out.println("Enter a performance:");
        int performance=sc.nextInt();
        if(performance>=90) {
        	if(leave>=5) {
        		base_salary-=(leave-5)*500;
                System.out.println(base_salary);
        	}
        	else {
        	    System.out.println(base_salary);
        	}
        }
        else if(performance>=75) {
        	if(leave>=5) {
        		base_salary-=(leave-5)*500;
        		  System.out.println(base_salary);
        	}
        	else {
        		base_salary*=0.02;
        		  System.out.println(base_salary);
        	}
        }
        else {
        	if(performance<=75) {
        		base_salary-=(leave-5)*500;
      		  System.out.println(base_salary);
      	}
      	    else {
      		base_salary*=0.05;
      		  System.out.println(base_salary);
      	}
        		
        	}
        }
	}


