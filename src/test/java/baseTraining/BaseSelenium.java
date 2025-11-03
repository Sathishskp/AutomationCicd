package baseTraining;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseSelenium {


	//public static ChromeDriver driver;
	
	public static Properties prop;
	
	private static final ThreadLocal<RemoteWebDriver> tlDriver = new ThreadLocal<RemoteWebDriver>();

	
	public RemoteWebDriver getDriver() {
		return tlDriver.get();
	}
	
	
	public void setDriver() {
	tlDriver.set(new ChromeDriver());
	}
	

	@BeforeMethod
	public void preCondition() throws IOException {
		
		FileInputStream fis = new FileInputStream("src/test/resources/Config.properties");

		prop = new Properties();


		prop.load(fis);

		//driver=new ChromeDriver();
		setDriver();
		
		getDriver().get(prop.getProperty("Url"));

		getDriver().manage().window().maximize();


	}
	
	@AfterMethod
	public void postCondition() {
		getDriver().quit();
	}




	
}
