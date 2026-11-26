package Pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class homepage extends baseclass {

	public homepage(WebDriver driver) {
		super(driver);
	
	}
@FindBy(xpath="//input[@placeholder='Username']")
WebElement username;
@FindBy(xpath="//input[@placeholder='Password']")
WebElement password;
@FindBy(xpath="//button[@type='submit']")
WebElement login;
@FindBy(className="oxd-userdropdown-name")
WebElement profile;
@FindBy(xpath=("//a[normalize-space()='Logout']"))
WebElement logout;
	
public void setusername(String name )
{
	username.sendKeys(name);
}
public void setpassword(String pass)
{
	password.sendKeys(pass);
}
public void button() {
	login.click();
}
public void searchoption()
{

	Actions y=new Actions(driver);
	y.doubleClick(profile).perform();
}
public void close()
{
	
	
	logout.click();
}
	

}

