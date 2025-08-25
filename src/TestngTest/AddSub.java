package TestngTest;

import org.testng.annotations.Parameters;
import org.testng.annotations.*;
//import org.testng.annotations.Test;

public class AddSub {
	@Parameters({"a","b"})

	@Test
	public void add(int a,int b)
	{
		int c= a+b;
		System.out.println("Add output:"+c);
		//return c;
	}
	@Parameters({"a","b"})
	@Test
	public void subtract(int a,int b)
	{
		int c= a-b;
		System.out.println("Sub output:"+c);
		//return c;
	}
	@Parameters({"c","d"})
	@Test
	public void printdata1(int a,int b)
	{
		
		System.out.println(a+b*a);
		//return c;
	}
	@Parameters({"c","d"})
	@AfterMethod
	public void printdata2(int a,int b)
	{
		
		System.out.println(b+a/a);
		//return c;
	}
	
}
