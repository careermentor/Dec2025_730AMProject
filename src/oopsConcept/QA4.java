package oopsConcept;

public class QA4 extends QA2 implements QA3I
{

	public void div(int a, int b)
	{
		int c = a/b;
		System.out.println("div of a&b: " + c);
	}
	
	public static void main(String[] args) 
	{
		/*
		DemoEncapsulation de_q4 = new DemoEncapsulation();
		System.out.println(de_q4.getName());
		System.out.println(de_q4.getAge());
		*/
	
		QA4 q4 = new QA4();
		q4.div(40, 20);
		
		//q3.mul(20, 30);
		
		q4.subs(20, 30);
		
		q4.sum(20, 30);
		
		q4.qa3im();
		
		//QA1 abc = new QA1();
		//abc.sum(20, 30);
		
		//System.out.println(q4.x);
		
	}

	
	public void qa3im() {
	System.out.println("this is QA3I method");
		
	}
	
}
