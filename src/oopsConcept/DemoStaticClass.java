package oopsConcept;

public class DemoStaticClass 
{

	static int x = 100;
	static int y = 200;
	
	int z  =300;
	
	public static void meth1()
	{
		
		System.out.println(x);
	}
	
	public void meth2()
	{
		System.out.println("this is non-static method");
	}
	
	public static void main(String[] args) 
	{
	
		meth1();
		
		DemoStaticClass ds = new DemoStaticClass();
		ds.meth2();
		
		
		System.out.println(y);
		
		System.out.println(ds.z);
		
	}
}
