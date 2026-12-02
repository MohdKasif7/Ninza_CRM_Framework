package generic_utility;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import com.fasterxml.jackson.core.JsonParseException;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class FileUtility {

	public static String getDataFromJsonFile(String key) throws IOException, ParseException {
//		Get Data From JSON File
		FileReader fr = new FileReader("./src/test/resources/cd.json");

		JSONParser parser = new JSONParser();
		Object obj = parser.parse(fr);

		JSONObject Jobj = (JSONObject) obj;

		String value = Jobj.get(key).toString();
		return value;

	}

	public static String getDataFromExcelFile(String Sheet, int RowIndex, int CellIndex)
			throws EncryptedDocumentException, IOException {

		FileInputStream fis = new FileInputStream("./src/test/resources/Ninza_Crm.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet st = wb.getSheet(Sheet);
		Row rw = st.getRow(RowIndex);
		Cell cl = rw.getCell(CellIndex);

		String Value = cl.getStringCellValue();
		return Value;

	}

}
