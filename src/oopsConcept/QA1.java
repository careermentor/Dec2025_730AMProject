package oopsConcept;

public class QA1 
{
	
	public QA1()
	{
		System.out.println("this is QA1 constructor");
	}

	int x = 500;
	
	public void sum(int a, int b)
	{
		int c = a+b;
		System.out.println("Sum of a&b: " + c);
	}
	
	
	
	public void sum()
	{
		int a = 20;
		int b = 30;
		int c = a+b;
		System.out.println("Sum of a&b: " + c);
	}
	
	public void sum(int a, float b)
	{
		float c = a+b;
		System.out.println("Sum of a&b: " + c);
	}
	
	public void sum(int a, int b, int c)
	{
		int d = a+b+c;
		System.out.println("Sum of a&b&c: " + d);
	}
	
	public static void main(String[] args) 
	{
	
		QA1 q1 = new QA1();
		q1.sum(20, 30);
		q1.sum(20, 30.5f);
		System.out.println(q1.x);
		main(5);
		
		DemoStaticClass.meth1();
		
	}
	
	public static void main(int num) 
	{
		int sqrt = num*num;
		System.out.println(sqrt);
	}
	
}
