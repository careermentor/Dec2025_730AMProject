package demoTestNG;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestScenario
{

	@Test
	public void first_testcase()
	{
		//Step1
		System.out.println("first_testcasec");
		
		//Assert.assertEquals("Hello", "Hello world");  //failed  --hard assertion
		
		SoftAssert sa = new SoftAssert();
		sa.assertEquals("Hello", "Hello world");  //fails
		
		System.out.println("this step1 is working");
		
		
		//step2
		
		System.out.println("This is step2");
		
		sa.assertEquals("Hello", "Hello world");  //fails
		
		System.out.println("this step2 is working");
		
		sa.assertAll();
	}
	
	
	@Test(groups="Smoke")
	public void second_testcase()
	{
		System.out.println("second_testcase");
	}
	
	@Test(groups="Sanity")
	public void third_testcase()
	{
		System.out.println("third_testcase");
	}
	
	@Test(groups="Rel_March2026")
	public void forth_testcase()
	{
		System.out.println("forth_testcase");
		
		Assert.assertEquals("Hello", "Hello world");
	}
	
	@Test
	public void fifth_testcase()
	{
		System.out.println("fifth_testcase");
	}
	
	@Test(groups="Regression")
	public void sixth_testcase()
	{
		System.out.println("sixth_testcase");
	}
	
	@Test
	public void seventh_testcase()
	{
		System.out.println("seventh_testcase");
		
		Assert.assertEquals("Hello", "Hello world");
	}
	
}
