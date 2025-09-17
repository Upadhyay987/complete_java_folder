package javacode;

import java.util.Scanner;

public class New {

	public static void main(String[] args) {
		
		Scanner obj = new Scanner(System.in);

        System.out.println("Enter your age:- ");
        int age = obj.nextInt();
          

        System.out.println("Enter your name please:- ");
        String name = obj.nextLine();

        System.out.println("Age:- " + age);
        System.out.println("Name:- " + name);
	}

}

