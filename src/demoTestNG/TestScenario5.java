package demoTestNG;

import org.testng.annotations.Test;

public class TestScenario5
{

	@Test
	public void first_testcase()
	{
		System.out.println("first_testcasec");
	}
	
	
	@Test(groups={"Smoke","Sanity"})
	public void second_testcase()
	{
		System.out.println("second_testcase");
	}
	
	@Test(groups={"Regression","Sanity"})
	public void third_testcase()
	{
		System.out.println("third_testcase");
	}
	
	@Test
	public void forth_testcase()
	{
		System.out.println("forth_testcase");
	}
	
	@Test
	public void fifth_testcase()
	{
		System.out.println("fifth_testcase");
	}
	
	@Test(groups={"Smoke","Sanity"})
	public void sixth_testcase()
	{
		System.out.println("sixth_testcase");
	}
	
	@Test
	public void seventh_testcase()
	{
		System.out.println("seventh_testcase");
	}
	
}
