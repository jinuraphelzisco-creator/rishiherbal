package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Rishicart {

	WebDriver driver;
	
	@FindBy(xpath = "//*[@id=\"cart-btn-toggle\"]")
	WebElement cart;
	@FindBy(xpath = "//*[@id=\"cart-dropdown\"]/div/div/div[2]/a")
	WebElement chckout;
	@FindBy(xpath = "/html/body/div[1]/div[2]/div/div[2]/div[3]/div/a[1]")
	WebElement prcdchckout;
	@FindBy(xpath = "//*[@id=\"cart_variant_id_8602684\"]/div[2]/a")
	WebElement delcart;
	
	public Rishicart(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void cartclk()
	{
		cart.click();
	}
	
	public void chckoutclk()
	{
		chckout.click();
	}
	
	public void prcdchkoutclk()
	{
		prcdchckout.click();
	}
	
	public void delcartclk()
	{
		delcart.click();
	}
}
