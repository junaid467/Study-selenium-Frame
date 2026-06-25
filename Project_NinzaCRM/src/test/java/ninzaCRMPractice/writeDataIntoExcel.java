package ninzaCRMPractice;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class writeDataIntoExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
	
//Create object for file input stream class
		
		FileInputStream fis = new FileInputStream("C:\\Eclipse\\Project_NinzaCRM\\src\\test\\resources\\writingDataIntoExcel.xlsx");
		
		//Open WorkBook in read mode
		
		Workbook wb = WorkbookFactory.create(fis);
		
		//get sheet
		
		Sheet sh = wb.getSheet("Sheet1");
		
		//navigate to row
		
		Row r = sh.getRow(0);
		
		//create a cell
		
		Cell c = r.createCell(1);
		
		//specify value to be entered
		
		c.setCellValue("Hello");
		
		//open work in write mode
		
		FileOutputStream op = new FileOutputStream("C:\\Eclipse\\Project_NinzaCRM\\src\\test\\resources\\writingDataIntoExcel.xlsx");
		
		// write and save file
		
		wb.write(op);
		
		// close workbook
		
		wb.close();
	}

}
