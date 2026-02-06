package firstPkg;

public class ArthOperation
{

	String Title;
	String Author;
	
	/*
	public ArthOperation()
	{
		int a = 100;
		int b = 200;
		
		int c = a+b;
		
		System.out.println(c);
		
		Title="Born To Teach";
		Author="Santosh Modi";
		
		System.out.println(Title);
		
	}
	*/
	
	public ArthOperation(int a, int b)
	{
		int c  =a+b;
		System.out.println(c);
		
	}
	
	
	
	public int addition(int a, int b)
	{
		int c  =a+b;
		System.out.println(c);
		return c;
	
	}
	
	//25, 35, 45
	//y=25+35
	//y+45
	
	public int sum()
	{
		int a = 20;
		int b = 30;
		
		int c = a+b;
		
		System.out.println(c);
		return c;
		
	}
	
	public static void main(String[] args)
	{
	
		ArthOperation ao1 = new ArthOperation(20, 30);  //objedct of the class
		ArthOperation ao2 = new ArthOperation(30, 40);  //objedct of the class
		//constructor will be automatically getting called, when create object of the class
		
		int x = ao2.sum();
		
		int y = ao2.addition(25, 35);
		ao1.addition(y, 45);
	}
	
}
