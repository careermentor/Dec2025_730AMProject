package firstPkg;

 public class Calculations 
{

	public Calculations()
	{
		 int a = 20;
			int b = 30;
			 
			int c = a+b;
			System.out.println("constructor's sum of 2 numbers: " + c);
			
			
			//Calculations cal = new Calculations();
			
	}
	
	public String loc = "USA";
	
	 public String sum()
	{
		 int a = 20;
		int b = 30;
		 
		int c = a+b;
		//System.out.println("sum of 2 numbers: " + c); //50
		
		boolean d = true;
		
		String e = "Java";
		
		return e;
		
		/*
		System.out.println(a+b); //50
		
		System.out.println(a); //20
		
		System.out.println("a"); //a
		
		System.out.println("a" + "b");  //ab
		
		System.out.println("a" + 30); //a30
		*/
		
	}
	 
	 public int addition(int a, int b)  //with arguments/parameters
	 {
		  int c  =a+b;
		 System.out.println("Addition of a&b: " + c);
		return c;
	 }
	
	 
	 //40,50,60
	// 40+50
	// x+60
	 
	 
	 public void subs()
	{
		 int a = 20;
			int b = 30;
		int c = a-b;
		System.out.println("differnece between a&b: " + c);
	}
	
	public static void main(String[] args) 
	{
		Calculations cal = new Calculations();
		
		
		cal.sum();
		cal.subs();
		/*
		System.out.println(cal.loc);
		
		String x = cal.sum();
		
		System.out.println(x);
		
		
		//cal.addition(x, 40);
		int y = cal.addition(40, 50);
		cal.addition(y, 60);
		
		*/
	}
	
}
