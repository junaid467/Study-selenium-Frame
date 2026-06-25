package ninzaCRMPractice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadMutipleDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		//Create object for file input stream class
		
		FileInputStream fis = new FileInputStream("C:\\Eclipse\\Project_NinzaCRM\\src\\test\\resources\\ReadMutipleData.xlsx");
		
		//Open WorkBook
		
		Workbook wb = WorkbookFactory.create(fis);
		
		//get sheet
		
		Sheet sh = wb.getSheet("Sheet1");
		
		for (int i = 1; i <= sh.getLastRowNum(); i++) {
			
		//String num = sh.getRow(i).getCell(0).getStringCellValue();
			//System.out.println(num);
			
			for (int j = 0; j < sh.getRow(i).getLastCellNum(); j++) {
				
				String data = sh.getRow(i).getCell(j).getStringCellValue();
				System.out.println(data);
				
			}
			
		}
		wb.close();

	}

}
