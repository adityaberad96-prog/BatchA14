package ObjectModule;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import crm.pom.Login;

public class HrmBase {
	public static WebDriver driver=null;
	public static void precondition() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	public static void login() {
		Login log=new Login (driver);
		log.getUsername().sendKeys("Admin");
		log.getPassword().sendKeys("admin123");
		log.getLoginButton().click();
	}


}


