package testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import Pageobject.homepage;
import testbases.baseclassdemo;

public class TCCOO1_TEST extends baseclassdemo  {
	@Test(groups = {"sanity"})
	public void test1() throws InterruptedException
	{
logger.info("Testing started");
		homepage x= new homepage(driver);
		logger.info("Username entered");
	//x.setusername("Admin");
	x.setusername(p.getProperty("username"));
	logger.info("Password entered");
	//x.setpassword("admin123");
	x.setpassword(p.getProperty("word"));
	Thread.sleep(5000);
	logger.info("login button click");
	x.button();
	logger.info("Sucessfully");
	x.searchoption();
	logger.info("Search for  logout");
	x.close();
	logger.info("Logout");


	}

}
