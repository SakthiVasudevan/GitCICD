package TestngTest;
import org.testng.annotations.Test;
public class StringReverse {
	@Test
	public void Stringreverse()
	{
		
		String name= "Sakthi";
		String reverseedname = strReverse1(name);
		System.out.println(reverseedname);
		int num = 123;

		String reversednumstr = strReverse1(Integer.toString(num));
		int reversednum = Integer.parseInt(reversednumstr);
		System.out.println(reversednumstr);
		System.out.println(reversednum);
	}

	public static String strReverse1(String value)
	{
	String reversestring ="";
	for (int i = 0; i<value.length(); i++)
	{
		reversestring = value.charAt(i)+reversestring;
		
	}
	//System.out.println(reversestring);
	return reversestring;
		}
		

}
