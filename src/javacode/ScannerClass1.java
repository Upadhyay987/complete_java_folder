package javacode;

import java.util.Scanner;

public class ScannerClass1 {

	public static void main(String[] args) {
		Scanner obj=new Scanner(System.in);
		System.out.println("Enter your name");
		
	    String name=obj.nextLine();
		
		System.out.println("Enter your address");
		String address =obj.nextLine();
		
		System.out.println("Enter your age");
		int age=obj.nextInt();
		obj.nextLine();
		
		System.out.println("Enter your height");
		float height=obj.nextFloat();
		
		System.out.println("Enter your Weight");
		double weight=obj.nextDouble();
		
		
		System.out.println("Name:" +name);
		System.out.println("Address:" +address);
		System.out.println("Age:" +age);
		System.out.println("Height:" +height);
		System.out.println("Weight:" +weight);
	}   

}
