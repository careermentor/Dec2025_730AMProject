package secondPkg;

import firstPkg.Calculations;

public class AnotherClass 
{

	public static void main(String[] args) 
	{
		Calculations cal = new Calculations();
		cal.sum();
		cal.subs();
		
		System.out.println(cal.loc);
		
		//System.out.println(cal.a);
	}
	
}
