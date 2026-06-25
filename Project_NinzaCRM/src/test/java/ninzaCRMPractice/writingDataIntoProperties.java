package ninzaCRMPractice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class writingDataIntoProperties {

	public static void main(String[] args) throws IOException {
	 
		FileOutputStream op = new FileOutputStream("C:\\Eclipse\\Project_NinzaCRM\\src\\test\\resources\\writingData.properties");
		
		Properties prop = new Properties();
		
	     prop.setProperty("url", "www.youtube.com");
	     
	     prop.store(op, "Data entered");

	}

}
