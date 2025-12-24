package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Rishilogin {

	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[1]/a")
	WebElement myacc;
	@FindBy(xpath="//*[@id=\"top-links\"]/ul/li[1]/ul/li[5]/a")
	WebElement login;
	@FindBy(xpath="//*[@id=\"cont-login-with-email\"]/form/div[1]/input")
	WebElement emlog;
	@FindBy(xpath="//*[@id=\"cont-login-with-email\"]/form/div[2]/input")
	WebElement empass;
	@FindBy(xpath="//*[@id=\"cont-login-with-email\"]/form/button[1]")
	WebElement log;
	
	public Rishilogin(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void myaccclick()
	{
		myacc.click();
	}
	
	public void loginclick()
	{
		login.click();
	}
	
	public void sndvalues(String em,String pass)
	{
		emlog.sendKeys(em);
		empass.sendKeys(pass);
	}
	
	public void logclick()
	{
		log.click();
	}
}
