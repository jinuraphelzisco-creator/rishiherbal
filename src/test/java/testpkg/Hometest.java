package testpkg;

import org.testng.annotations.Test;

import basepkg.Baseclass;

public class Hometest extends Baseclass{
	
	@Test(priority = 3)
	public void home() throws InterruptedException
	{
		ob1.healthclk();
		Thread.sleep(1000);
	}
	
	@Test(priority = 4)
	public void dropdownsel() throws InterruptedException
	{
		ob1.drpdwnclk();
		Thread.sleep(1000);
	}
	
	@Test(priority = 5)
	public void drpdwncnt()
	{
		int c=ob1.drpdwncount();
		System.out.println("The count is: "+c);
	}
	
	@Test(priority = 6)
	public void addtocart() throws InterruptedException
	{
		ob1.addcartclk();
		Thread.sleep(3000);
	}
}
