package hooks;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Hooks {
	public static WebDriver driver;
	
@Before
public void setup() {
	ChromeOptions ch=new ChromeOptions();
	ch.addArguments("--headless");
	WebDriverManager.chromedriver().setup();
	driver=new ChromeDriver(ch);
	driver.manage().window().maximize();
}
@After
public void tearDown() {
	driver.quit();
}
	

}
