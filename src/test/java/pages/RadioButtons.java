package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import baseTraining.BaseSelenium;

public class RadioButtons extends BaseSelenium {




	public RadioButtons redButon() {
		
		 WebElement redButton = getDriver().findElement(By.xpath("//input[@value='red']"));

		System.out.println("Red Button is Enabled : "+ redButton.isEnabled());
		System.out.println("Red Button is Selected : "+redButton.isSelected());
		
		return this;
	}
	
	
	public RadioButtons operaButon() {

	 WebElement operaBut = getDriver().findElement(By.xpath("//input[@value='Opera']"));

	System.out.println("Opera Button is Selected : "+operaBut.isSelected());
	return this;

	}

}
