package javacode;

import java.util.Scanner;

public class ScannerClass {

	public static void main(String[] args) {
		Scanner obj=new Scanner(System.in);
		System.out.println("Enter your name");
		String name=obj.nextLine();
		System.out.println("Enter your address");
		String address = obj.nextLine();
		
		System.out.println("Name:" +name);
		System.out.println("Address:" +address);

	}

}
