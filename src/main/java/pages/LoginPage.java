package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	    WebDriver driver;

	    By username = By.id("formEmail");
	    By password = By.id("formPassword");
	    By eyeIcon = By.xpath("//img[@class = 'passowrd-visible']");
	    By loginBtn = By.xpath("//button[@type = 'submit']");

	    public LoginPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void enterCredentials(String user, String pass) {
	    	driver.findElement(username).clear();
	    	driver.findElement(username).sendKeys(user);
	    	driver.findElement(password).clear();
	    	driver.findElement(password).sendKeys(pass);
	    }
	    
	    public void togglePasswordVisibility() {
	        driver.findElement(eyeIcon).click();
	    }
	    
	    public void clickLogin() {
	        driver.findElement(loginBtn).click();
	    }

	    public boolean isPasswordMasked() {
	        String type = driver.findElement(password).getAttribute("type");
	        return type.equals("password");
	    }
	    
	    public void errorMsg() {
	    	boolean isMsg = driver.findElement(By.xpath("//p[@class = 'normal-text']")).isDisplayed();
	    	if(isMsg == true) {
	    	String msg = driver.findElement(By.xpath("//p[@class = 'normal-text']")).getText();
	    	System.out.println("Login Status: " +msg);
	    	} else {
	    		System.out.println("Login Status: NA" );
	    	}
	    }
	    public void clearFields() {
	    	driver.findElement(username).clear();
	    	driver.findElement(password).clear();
	    }
}
