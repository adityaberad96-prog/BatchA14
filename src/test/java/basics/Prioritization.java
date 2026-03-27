package basics;

import java.time.Duration;

import org.testng.annotations.Test;

public class Prioritization {
	public static void main(String[] args) {
		
	}
	@Test
	public void csk() {
		WebDriver driver=new WebDriver();
	    driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.chennaisuperkings.com/");
		driver.close();
		
	}
	@Test
	
	public void mi() {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlywait(Duration.ofSeconds(15));
		driver.get("https://www.mumbaiindians.com/");
		driver.close();
		
	}

}
