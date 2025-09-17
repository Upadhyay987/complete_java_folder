package javacode;

import java.util.Scanner;

public class SimpleIFDemo {

	public static void main(String[] args) {
		Scanner obj=new Scanner(System.in);
		System.out.println("Enter your age");
		int age = obj.nextInt();
		if(age>=18)
		{
			System.out.println("Yes you are votar");
		}
		

	}

}