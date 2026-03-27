
package basics;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ChronologicalOrder {

	@Test
	public void beforeSuite() {
		System.out.println("Before Suite");
		
	}
	@Test
	public void beforeTest() {
		System.out.println("Before Test");
	}
	@BeforeClass
	public void beforeClass() {
		System.out.println("Before Class");
	}
	@BeforeMethod
	public void beforeMethod() {
		System.out.println("Before Method");
	}
	@Test
	public void test1() {
		System.out.println("Test1");
		
	}
	@AfterClass
	public void afterClass() {
		System.out.println("After Class");
	}
	@AfterMethod
	public void afterMethod() {
		System.out.println("After Method");
	}
}
