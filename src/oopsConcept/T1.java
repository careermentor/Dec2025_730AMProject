package oopsConcept;

public class T1 extends DemoAbsClass
{

	
	public void isEven(int num)
	{
		if(num%2==0)
		{
			System.out.println(true);
		}
		else
			System.out.println(false);
	}
	
	
	public void meth2() {
		
		System.out.println("this is my password");
		
	}

	public static void main(String[] args) {
		
		T1 t1 = new T1();
		t1.meth1();
		t1.meth2();
		
		t1.isEven(4);
		
		t1.isEven(5);
		
	}
	
}
