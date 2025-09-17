package javacode;

import java.util.Scanner;

public class Assignment1 {

	public static void main(String[] args) {
		
	//Question-1 Enter the no from user check no is even or odd.	
		int x;
		System.out.println("Enter your number");
		Scanner in =new Scanner (System.in);
		x=in.nextInt();
		if(x%2==0)
			System.out.println("Given no is even");
		else
			System.out.println("Given no is odd");
		
		

	}

}