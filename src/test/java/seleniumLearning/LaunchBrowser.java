package seleniumLearning;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchBrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeDriver driver = new ChromeDriver();

		driver.get("http://demo.automationtesting.in/Alerts.html");

		driver.manage().window().maximize();


		WebElement alertBox = driver.findElement(By.xpath("//button[@class='btn btn-danger']"));



		alertBox.click();
		

		Alert al = driver.switchTo().alert();
		
        String  alText	=	al.getText();
        System.out.println("Alert box message is : " + alText);

		al.accept();
		
		driver.findElement(By.xpath("//a[contains(text(),'Alert with OK &' )]")).click();
		driver.findElement(By.xpath("//button[@onclick='confirmbox()']")).click();
		
		al.accept();
		
		driver.quit();
		
		



	}

}
