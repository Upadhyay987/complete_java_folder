package javacode;

public class VariableDemo {
	int c=90;
	int d=100;
	static int a=12;
	static int  e=99;

	public static void main(String[] args) {
	int b=32;
	VariableDemo obj= new VariableDemo();
	int F = (a+b+obj.c+obj.d+e)/(a-b-obj.c-obj.d-e);
	
	System.out.println(F);
    
	}

}
