package property;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadPropertyFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		FileInputStream fis = new FileInputStream("src/test/resources/Config.properties");

		Properties prop = new Properties();


		prop.load(fis);
	}

}
