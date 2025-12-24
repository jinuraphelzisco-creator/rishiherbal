package testpkg;

import org.testng.annotations.Test;

import basepkg.Baseclass;

public class Logintest extends Baseclass{
	
	@Test(priority = 1)
	public void login() throws InterruptedException
	{
		ob.myaccclick();
		Thread.sleep(1000);
		ob.loginclick();
		Thread.sleep(1000);
		
	}
	
	@Test(priority = 2)
	public void sndvaluelogin() throws InterruptedException
	{
		ob.sndvalues("jinu1234@gmail.com", "Jinu1234");
		ob.logclick();
		Thread.sleep(1000);
	}
	
}

