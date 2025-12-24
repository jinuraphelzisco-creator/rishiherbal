package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Rishihome {

	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"menu\"]/ul/li[2]/a")
	WebElement health;
	@FindBy(id="input-sort")
	WebElement dropdwn;
	@FindBy(xpath="//*[@id=\"content\"]/div[3]/div[1]/div/div/div[2]/div/button")
	WebElement addcart;
	
	public Rishihome(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void healthclk()
	{
		health.click();
	}
	
	public void drpdwnclk()
	{
		Select sc=new Select(dropdwn);
		sc.selectByIndex(3);
	}
	
	public int drpdwncount()
	{
		Select sc1=new Select(dropdwn);
		return sc1.getOptions().size();
	}
	
	public void addcartclk()
	{
		addcart.click();
	}
}
