package javacode;

import java.util.Scanner;

public class Assignment2 {

	public static void main(String[] args) {
		//Question-2 Find out the count of odd and even no .
		Scanner in = new Scanner (System.in);
		int start,end;
		
		System.out.println("Enter the start of the range");
		start=in.nextInt();
		
		System.out.println("Enter the end of the range");
		end=in.nextInt();
		
		int evencount = 0;
        int oddcount = 0;
        
		for(int i=start;i<=end;i++)
		{
			if(i % 2 == 0)
			{
				evencount++;
			
			}
			else
			{
				oddcount++;
				
			}
		
		}
		
		System.out.println("Even no count:"+evencount);
		System.out.println("Odd no count:"+oddcount);	
	}

}
