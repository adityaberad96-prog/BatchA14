package basics;

import org.testng.annotations.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;

public class TestNgMainMethod {
	@Test
	public void main() {
		System.out.println("welcome to Testing");
		WebDriver driver=new ChromeDriver();

}
}
