package automateweb;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class loginpage {

	
	@Test
	public void validateloginpage() {
		WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.puneripattern.com/");
	driver.close();
	
	}
	
	}
