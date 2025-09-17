package javacode;

public class Inheritance {

	public static void main(String[] args) {
	Two22 obj =	new Two22();
	obj.add();
	obj.mult();
			
	}

}
class One11
{
	int a=100;
	int b=200;
	public void add()
	{
		int c=a+b;
		System.out.println(c);
		
	}
			
}
class Two22 extends One11

{
public void mult()	
{
	int d= a*b;
	System.out.println(d);
}
}
