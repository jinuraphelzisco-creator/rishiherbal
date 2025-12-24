package basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import pagepkg.Rishicart;
import pagepkg.Rishihome;
import pagepkg.Rishilogin;

public class Baseclass {

	public static WebDriver driver;
	public static Rishilogin ob;
	public static Rishihome ob1;
	public static Rishicart ob2;
	
	@BeforeTest
	public void open()
	{
		driver=new ChromeDriver();
		driver.get("https://rishiherbalindia.linker.store/");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
	}
	
	@BeforeMethod
	public void object()
	{
		ob=new Rishilogin(driver);
		ob1=new Rishihome(driver);
		ob2=new Rishicart(driver);
	}
	
	@AfterTest
	public void close()
	{
		driver.manage().deleteAllCookies();
		driver.quit();
	}
}
