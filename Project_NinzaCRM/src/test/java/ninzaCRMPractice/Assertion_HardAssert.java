package ninzaCRMPractice;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Assertion_HardAssert {

	
	
	@Test
	private void assertionDemo() {
		
String ExpectedResult = "Selenium";
		
		System.out.println("Test case execution completed");
		System.out.println("Line 1");
		String ActualResult = "Selenum";
		System.out.println("Actual result is :"+ ActualResult);
		Assert.assertEquals(ActualResult, ExpectedResult);
		
		System.out.println("Line 2");
		System.out.println("Line 3");
		System.out.println("Line 4");
		System.out.println("Line 5");
		System.out.println("Line 6");
		
		

	}
}
