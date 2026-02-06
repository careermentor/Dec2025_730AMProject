package oopsConcept;

public class QA2 extends QA1
{
	
	final int x = 100;  //global variable
	
	public void printValues()
	{
		//x=150;
		
		
		final int x = 200; //local variable
		//x=300;
		System.out.println(x);  //200
		
		System.out.println(this.x); //100
		
		System.out.println(super.x);
		
		super.sum(20, 30);
	}

	public QA2()
	{
		System.out.println("this is QA2 constructor");
	}
	
	public void subs(int a, int b)
	{
		int c = a-b;
		System.out.println("subs of a&b: " + c);
	}
	
	public void sum(int a, int b)
	{
		int c = a*a+b*b;
		System.out.println("Sum of a&b: " + c);
	}
	
	public static void main(String[] args) 
	{
	
		QA2 q2 = new QA2();
		
		q2.printValues();
		
		q2.sum(20, 30, 40);
		
		//q2.subs(20, 30);
		
		q2.sum(20, 30);
		//System.out.println(q2.x);
		
		//q2.qa1im();
		
		//QA1 abc = new QA1();
		//abc.sum(20, 30);
		
		
		
	}

	
	public void qa1im() {
		System.out.println("this is QA1I method");
		
	}
	
}
