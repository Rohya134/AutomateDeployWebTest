package automateweb;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class homepage {
	
	@Test
	public void validatehomepage() {
		WebDriver driver = new FirefoxDriver();
	driver.manage().window().maximize();
	driver.get("https://www.puneripattern.com/");
	driver.close();
	
	}

}
