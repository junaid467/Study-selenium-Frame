package ninzaCRMPractice;

import java.io.FileReader;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class ReadDataFromJson {

	public static void main(String[] args) throws Throwable {
	
	//step 1 : parse JSON file into Java object
		
		FileReader jsonFileRead = new FileReader("C:\\Eclipse\\Project_NinzaCRM\\src\\test\\resources\\commondata.json");
	
	//step 2: create object for JSONParser class
		
		JSONParser parser = new JSONParser();
		
		//step 3 : Read and parser Json file and cast to JSONArray
		
			Object parserObject = parser.parse(jsonFileRead);
		
		// Step 3 : convert java object to json object
		
		JSONObject JObject = (JSONObject) parserObject;
		
		//step 4: get values from json file by passing key
		
		Object key = JObject.get("URL");
		
		System.out.println(key);
		
		}

	}

