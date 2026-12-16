package javaPackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Test1 {
	
	@Test 
 public void a() {
	 WebDriverManager.chromedriver().setup();
	 WebDriver driver =new ChromeDriver();
	 driver.get("https://www.google.com/");
	 System.out.println("Hello Maven");
	 System.out.println(("Hello TestNg"));
	 System.out.println("Good morning GitHub");
	 System.out.println("Hello a   Branch");
	 
 }
}
