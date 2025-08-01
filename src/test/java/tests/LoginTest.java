package tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest{

		
		@DataProvider(name = "loginCredentials") //FOR MULTIPLE TEST CASES
		public Object[][] getLoginCredentials(){
			return new Object[][]{
			{"wrong@user.com", "user1234"},
			{"test@user.com", ""},
			{"", "user1234"},
			{"", ""}
			};
		}
	
	    @Test(priority = 3)
	    public void testLoginButtonDisabledWhenFieldsAreEmpty() throws Exception {
	    	System.out.println("++++ BLANK FIELD LOGIN TEST ++++");
	    	LoginPage login = new LoginPage(driver);
	    	login.clearFields();
	    	login.clickLogin();		//CLICK ON LOGIN BUTTON
	        login.errorMsg();      //UI CHANGE VALIDATION
	        System.out.println("LOGIN BUTTON DISABLED: FIELDS ARE EMPTY");
	        System.out.println();
	    }

	    @Test(priority = 2, dataProvider = "loginCredentials")
	    public void testInvalidLoginShowErrorMsg(String username, String password) throws InterruptedException {
	    	System.out.println("++++ TEST INVALID LOGIN SHOW MSG ++++");
	        LoginPage login = new LoginPage(driver);
	        login.enterCredentials(username, password);	//ENTERING CREDENTIALS
	        Thread.sleep(1000);
	        login.clickLogin();		//CLICK ON LOGIN BUTTON	
	        Thread.sleep(1000);
	        System.out.print("Login Status: " );
	        login.errorMsg();		//UI CHANGE VALIDATION
	        System.out.println();
	    }

	    @Test(priority = 1)
	    public void testPasswordMaskedbutton() {
	    	System.out.println("++++ TEST FOR MASKED BUTTON ++++");
	        LoginPage login = new LoginPage(driver);
	        login.enterCredentials("test@user.com", "password");
	        Assert.assertTrue(login.isPasswordMasked());
	        System.out.println("Masked: " +login.isPasswordMasked());
	        login.togglePasswordVisibility();
	        Assert.assertFalse(login.isPasswordMasked());
	        System.out.println("Masked: " +login.isPasswordMasked());
	        System.out.println();
	    }
	    @Test(priority = 0)
	    public void ValidatePageElements() {
	    	String title = driver.getTitle();
	    	System.out.println("Page Title: " +title);
	    	Assert.assertEquals("Janitri", title);
	    	
	    	boolean lgnbtn = driver.findElement(By.xpath("//button[@type = 'submit']")).isDisplayed();
	    	System.out.println("Login Button Visible: " +lgnbtn);
	    	
	    	boolean userid = driver.findElement(By.id("formEmail")).isDisplayed();
	    	System.out.println("UserID field Displayed: " +userid);
	    	
	    	boolean pass = driver.findElement(By.id("formPassword")).isDisplayed();
	    	System.out.println("Password field Displayed: " +pass);
	    }
}
