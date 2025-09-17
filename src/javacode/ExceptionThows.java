package javacode;

import java.util.Scanner;

public class ExceptionThows {

	public static void main(String[] args) {
		
ExceptionThows abc = new ExceptionThows();

try
{
abc.div();
}
catch(Exception obj)
{
	System.out.println("Somthing went wrong");
	
}
	}
public void div() throws Exception
{
	Scanner obj = new Scanner(System.in);
	System.out.println("enter two numbers");
int a= obj.nextInt();
int b= obj.nextInt();
int c=a/b;

}
}
