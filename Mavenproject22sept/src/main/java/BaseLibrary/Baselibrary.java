package BaseLibrary;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
public class Baselibrary 
{
   @Test
	public void launchurl()
	{
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.flipkart.com/login-1/p/itme4600121c9782");
	}
}
