package demo;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class SampleTest {
	@Test
	public void case1() {
		Reporter.log("This is case1", true);
	}
	
	@Test
	public void case11() {
		Reporter.log("This is case11", true);
	}
}
