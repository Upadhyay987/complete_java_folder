package javacode;

import java.util.Scanner;

public class ExceptionTry {

	public static void main(String[] args) {
		
Scanner obj=new Scanner (System.in);
System.out.println("Enter your age");
	
try
{
	int age=obj.nextInt();
	System.out.println("your age="+age);
}
catch(Exception e)

}
	System.out.println("Please enter only digit nothing else");
	}

}