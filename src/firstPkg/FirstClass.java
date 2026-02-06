package firstPkg;

public class FirstClass 
{

	//global variable
	final int a = 100;
	float b = 100.5f;
	char c = 'X';
	boolean d = true;
	String e = "Java";
	
	String tool = "Selenium";
	
	public void printValues()
	{
		//a=500;  //global variable
		
		final int a = 200;  //local variable
		//a=300;
		System.out.println(a);  //200
		
		System.out.println(this.a);  //global variable
		
		System.out.println(b);  //100.5
		System.out.println(c);
		System.out.println(d);
		System.out.println(e);
	}
	
	
	public void printValues_a()
	{
		System.out.println(a);  //100  //500
		
		b=200.5f;
		System.out.println(b); //200.5
		
	}
	
	public static void main(String[] args) 
	{
	
		FirstClass fc = new FirstClass();  //object of the class
		
		
		
		fc.printValues();  //b=100.5 or 200.5
		fc.printValues_a();  //a=
		
		System.out.println(fc.tool);
		
	
		
		//SecondClass sc = new SecondClass();
		//sc.main(args);
	}
	
}
