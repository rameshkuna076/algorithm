package generic_utilities;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class Readjson {
	public static void main(String[] args) throws FileNotFoundException, IOException, ParseException {
		JSONParser p = new JSONParser();
		Object obj = p.parse(new FileReader("C:\\Users\\rames\\OneDrive\\Documents\\cd.json"));
		
		JSONObject map =(JSONObject)obj;
		
		System.out.println(map.get("browser"));
		System.out.println(map.get("url"));
		System.out.println(map.get("username"));
		System.out.println(map.get("password"));
	}

}
