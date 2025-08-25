package TestngTest;

//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.BeforeMethod;
import org.testng.annotations.*;

public class MultiplyDivide {
	//int a,b;
	@Parameters({"c","d"})
	@Test
	public void multiply(int a,int b)
	{
		int c= a*b;
		
		System.out.println("Multiply output:"+c);
	//	return c;
	}
	@Test(dependsOnMethods= {"getData"})
	public int divide(int a,int b)
	{
		int c= a/b;
		System.out.println("Divide output:"+c);
		return c;
	}
	@Parameters({"c","d"})
	@AfterSuite
	public void modulus(int a,int b)
	{
		int c= a%b;
		System.out.println("Modulus output:"+c);
		//return c;
	}
	@Test
	public void getData()
	{
//	
		int divideOp = divide(10,3);
	System.out.println(divideOp);
//		int modulusOp = modulus(10,3);
//		System.out.println(modulusOp);
//		
	}
//	@BeforeMethod
//	public void pauseasndb()
//	{
//		this.a = 20;
//		this.b=6;
//		
//	}

}
