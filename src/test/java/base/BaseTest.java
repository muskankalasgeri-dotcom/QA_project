package base;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class BaseTest {

	protected WebDriver driver;

    @BeforeMethod
    public void setup() throws Exception {
    	System.setProperty("webDriver.chrome.driver", "C:\\Users\\MUSKAN\\Desktop\\Selenium Jars\\Chrome driver\\chrome.exe");
    	Thread.sleep(1000);
//    To Handle Notification
      Map<String, Object> prefs = new HashMap<>();
      prefs.put("profile.default_content_setting_values.notifications", 2);

      ChromeOptions options = new ChromeOptions();
      options.setExperimentalOption("prefs", prefs);
      options.addArguments("--incognito");

        driver = new ChromeDriver(options);

        driver.get("https://dev-dash.janitri.in");
        Thread.sleep(1000);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterMethod
    public void teardown() {
        driver.quit();
    }
	
}
