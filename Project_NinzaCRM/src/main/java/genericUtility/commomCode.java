package genericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class commomCode {
	
	
	public String getDatafrompropertiesFile(String key) throws IOException
	{
FileInputStream ip = new FileInputStream("C:\\Eclipse\\Project_NinzaCRM\\src\\test\\resources\\credentials.properties");
		Properties prop = new Properties();
		prop.load(ip);
		String link = prop.getProperty(key);
		return link;
		
		
	}
	
	public String getDatafromexcelFile(String sheetname, int Row, int Cell) throws EncryptedDocumentException, IOException
	{
FileInputStream fis = new FileInputStream("C:\\Eclipse\\Project_NinzaCRM\\src\\test\\resources\\ReadMutipleData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String value = wb.getSheet(sheetname).getRow(Row).getCell(Cell).getStringCellValue();
		return value;
		
	}
	
	public String getDatafromJsonFile(String key) throws IOException, ParseException
	{
		FileReader jsonFileRead = new FileReader("C:\\Eclipse\\Project_NinzaCRM\\src\\test\\resources\\commondata.json");
		JSONParser parser = new JSONParser();
		Object parserObject = parser.parse(jsonFileRead);
		JSONObject JObject = (JSONObject) parserObject;
		
		String value = JObject.get(key).toString();
		
		return value;
		
	}
	
	public void toWriteDataIntoPropertiesFile(String key, String value) throws IOException
	{	
	FileOutputStream op = new FileOutputStream("C:\\Eclipse\\Project_NinzaCRM\\src\\test\\resources\\writingData.properties");
	
	Properties prop = new Properties();
	
     prop.setProperty(key,value);
     
     prop.store(op, "Data entered");
     
	}
     
     public void toWriteDataIntoExcelFile(String Sheetname, int RowNum, int CellNum, String value ) throws EncryptedDocumentException, IOException
     
     {
     
     FileInputStream fis = new FileInputStream("C:\\Eclipse\\Project_NinzaCRM\\src\\test\\resources\\writingDataIntoExcel.xlsx");
		
		//Open WorkBook in read mode
		
		Workbook wb = WorkbookFactory.create(fis);
		
		wb.getSheet("Sheet1").getRow(0).createCell(1).setCellValue(value);
		
		//open work in write mode
		
		FileOutputStream op = new FileOutputStream("C:\\Eclipse\\Project_NinzaCRM\\src\\test\\resources\\writingDataIntoExcel.xlsx");
		
		// write and save file
		
		wb.write(op);
		
		// close workbook
		
		wb.close();
		
     }

	public String getDataFromPropertiesFile(String string) {
		// TODO Auto-generated method stub
		return null;
	}
	
/*
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		String result = togetDatafrompropertiesFile("URL");
		System.out.println(result);
		
		String op = excelFile("Sheet1",0,1);
		System.out.println(op);
		
                 //(or)
		
		//commomCode excelData = new commomCode();
		//String data = excelData.excelFile("Sheet1", 1, 1);
		//System.out.println(data);
		
                  //(or)		
		
		//System.out.println(excelData.excelFile("Sheet1", 0, 0));
		
	}
*/
	
	
}
