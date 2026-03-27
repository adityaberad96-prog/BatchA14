package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDWS {
	@DataProvider(name="DWSLogin")
	public object[][] sender(){
		object[][]obj=new object[3][2];
		obj[0][0]="admin01@gmail.com";
		obj[0][1]="admin01";
		obj[1][0]="admin02@gmail.com";
		obj[1][1]="Admin02";
		obj[2][0]="admin03@gmail.com";
		obj[2][1]="admin03";
		return obj;
	}
	@Test(dataProvider="dwslogin")
	
	public void reciever(String username,String password)throws InterruptedException{
		WebDriver driver=new WebDriver();
		driver.manage().timeouts().implicitlywait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendkeys(username);
		driver.findElement(By.name("password")).sendkeys(password);
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		Thread.sleep(3000);
		driver.close();
	}

}
