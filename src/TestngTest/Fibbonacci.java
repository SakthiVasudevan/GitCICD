package TestngTest;
import org.testng.annotations.*;
public class Fibbonacci {
	@BeforeTest
	public void fibbonacci() {
	int a=0;
	int b=1;
	int c=0;
	int count = 10;
	System.out.println(a);
	System.out.println(b);
	for (int i=0;i<count-1;i++)
	{
		c=a+b;
		System.out.println(c);
		a=b;
		b=c;
		
	}
	
	}
}
