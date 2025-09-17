package javacode;

public class VariableDemoQ3 {
	static int a=12;
	int c=90;
	int d=100;
	static int e=99;

	public static void main(String[] args) {
		
    int b=32;
    VariableDemoQ3 obj=new VariableDemoQ3();
    int F=(a/b+b/obj.c+obj.c/obj.d+obj.d/e);
    System.out.println(F);
	}

}
