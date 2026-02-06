package oopsConcept;

public abstract class DemoAbsClass
{

	int x = 100;
	
	
	public void meth1()
	{
		x=200;
		System.out.println("this is concrete method");
		System.out.println(x);
	}
	
	public abstract void meth2();
	
	public static void main(String[] args) {
		
		//DemoAbsClass ac = new DemoAbsClass();
		//ac.meth1();
		
	}
	
}
