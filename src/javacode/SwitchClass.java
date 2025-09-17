package javacode;
import java.util.Scanner;
public class SwitchClass {

	public static void main(String[] args) {
	 Scanner obj = new Scanner (System.in);
	 System.out.println("Enter your value:-");
	 int month =obj.nextInt ();
	 switch (month)
	 {
	 case 1 :
		 System.out.println("Jan");
         break;
	 case 2:
		 System.out.println("Feb");
		 break;
	 case 3:
		 System.out.println("March");
	     break;
	     default:
	    	 System.out.println("Invalid input");
	    	 break;
	     
	 
	 }		 
	 
	}

}
