package ninzaCRMPractice;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners (ninzaCRMPractice.Demo_Listeners.class)

public class Listeners_MainClass {
	
	@Test
	private void listen() {
		
		String ExpectedResult = "Selenium";
		String ActualResult = "Selnium";
		
		Assert.assertEquals(ActualResult, ExpectedResult);
		
	}
}
