package testCases;

import org.testng.annotations.Test;

import baseTraining.BaseSelenium;
import pages.RadioButtons;

public class TestCaseRadioButton extends BaseSelenium {

	
	@Test
	public void radioButtonVerify() {
		
		new RadioButtons()
		.redButon()
		.operaButon();
		

}
	
}

