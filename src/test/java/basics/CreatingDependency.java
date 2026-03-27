package basics;

import java.time.Duration;
import java

public class CreatingDependency{
	
	
	public void createAccount() throws InterruptedException{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.mumbaiindians.com/");
		Thread.sleep(2000);
}
