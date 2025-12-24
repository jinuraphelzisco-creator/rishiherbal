package testpkg;

import org.testng.annotations.Test;

import basepkg.Baseclass;

public class Carttest extends Baseclass{
	
	@Test(priority = 7)
	public void cartview() throws InterruptedException
	{
		ob2.cartclk();
		Thread.sleep(1000);
		ob2.chckoutclk();
		Thread.sleep(5000);
	}
	
	@Test(priority = 8)
	public void prcdcheckout()
	{
		ob2.prcdchkoutclk();
	}
	
	//@Test(priority = 9)
	//public void cartclr()
	//{
	//	ob2.delcartclk();
	//}
}
