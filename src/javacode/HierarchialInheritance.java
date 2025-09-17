package javacode;

public class HierarchialInheritance {

	public static void main(String[] args) {

		Three33 obj = new Three33();
		obj.add();
		obj.div();

		Two22 obj1 = new Two22();
		obj1.mult();

	}

}

class one11 {
	int a = 10;
	int b = 20;

	public void add()

	{
		int c = a + b;
		System.out.println(c);
	}
}

class Two22 extends one11 {
	public void mult()

	{
		int d = a * b;
		System.out.println(d);

	}
}

class Three33 extends one11 {
	public void div()

	{
		int e = a /b;
		System.out.println(e);
	}
}
