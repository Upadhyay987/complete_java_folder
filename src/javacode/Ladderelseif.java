package javacode;

import java.util.Scanner;


public class Ladderelseif {

	public static void main(String[] args) {
		{
		int x,y,z;
		System.out.println("Enter your age");
		
		Scanner in=new Scanner(System.in);
		x=in.nextInt();
		y=in.nextInt();
		z=in.nextInt();
		
		if(x > y && x > z)
			System.out.println("First no is lagest");
		else if(y > x && y > z)
			System.out.println("second no is largest");
		else if (z > x && z >y )
			System.out.println ("Third no is largest");
		else
			System.out.println("Entered no are no distinct");
		
		}
			
			
		
	}

}
