package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	WebDriver driver;
	@FindBy(id="user-name")
	WebElement user;
	
	@FindBy(id="password")
	WebElement passw;
	
	@FindBy(id="login-button")
	WebElement clk;
	
	public LoginPage(WebDriver Driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void setUname(String uname) {
//		WebElement user=driver.findElement(By.id("user-name"));
		user.sendKeys(uname);
	}
	public void setPassw(String pass) {
//		WebElement passw=driver.findElement(By.id("password"));
		passw.sendKeys(pass);
	}
	public void setClick() {
//		WebElement clk=driver.findElement(By.id("login-button"));
		clk.click();
	}

}
