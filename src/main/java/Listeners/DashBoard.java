package Listeners;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DashBoard {
	
	public void main1() {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.chennaisuperkings.com/");
		driver.close();
		System.out.println("I am main1");
	}
	public void main2() {
		WebDriver driver=new ChromeDriver();
		((Object) driver.manage().timeouts()).maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.chennaisuperkings.com/");
		driver.close();
		System.out.println("I am main2");
	}
	public void main3() {
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.chennaisuperkings.com/");
		driver.close();
		System.out.println("I am main3");
}
}