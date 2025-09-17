package javacode;

import java.util.Scanner;

public class Gratestno {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	
	
	Scanner input_1 = new Scanner (System.in);	
	

System.out.println("enter your first no");
int num1=input_1.nextInt();

System.out.println("Enter your second no");
int num2=input_1.nextInt();

System.out.println("Enter your third no");
int num3=input_1.nextInt();


if(num1 > num2 && num1 > num3)
{
System.out.println(" gratest number is one");
}

else if(num2 > num3 && num2 > num1)
{
System.out.println(" gratest number  is two");
}
else
{
	System.out.println (" gartest number is three ");
}
}
}