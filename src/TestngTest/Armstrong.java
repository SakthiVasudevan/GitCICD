package TestngTest;
import org.testng.annotations.Test;
public class Armstrong {

@Test
public void armstrong() {
	int a =153;
	int e=a;
	int c=0;
	while(e%10 != 0)
	{ 
		int d=e%10;
		c=c+(d*d*d);
		System.out.println(c);
		e =e/10;
	}
	if (c == a)
	{
		System.out.println(a +"is an Armstrong Number");
	}
	else
	{
		System.out.println(a +"is not an Armstrong Number");
	}

}}
