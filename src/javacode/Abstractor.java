package javacode;

public class Abstractor {

	public static void main(String[] args) {
		Ab1 obj = new Ab2();
		obj.add();
		obj.div();
		
	}

}
abstract class Ab1
{
	abstract public void add ();
	abstract public void div();
	
}
class Ab2 extends Ab1{

	public void add() {
		
		System.out.println("Hi I am add");
	}
  public void div()
{
	System.out.println("Hi I am div");
	
}
}
