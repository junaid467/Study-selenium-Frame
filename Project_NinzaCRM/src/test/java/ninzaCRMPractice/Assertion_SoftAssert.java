package ninzaCRMPractice;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assertion_SoftAssert {
	
	@Test
	private void softAssertDemo() {
		
        String ExpectedResult = "Selenium";
		
		System.out.println("Test case execution completed");
		System.out.println("Line 1");
		String ActualResult = "Selenum";
		System.out.println("Actual result is :"+ ActualResult);
		
          SoftAssert soft = new SoftAssert();
		
		soft.assertEquals(ActualResult, ExpectedResult);
		
		System.out.println("Line 2");
		System.out.println("Line 3");
		System.out.println("Line 4");
		System.out.println("Line 5");
		System.out.println("Line 6");
		
		
		soft.assertAll(); //mandatory

	}

}
