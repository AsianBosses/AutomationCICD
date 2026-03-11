package Data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReader {

	public List<HashMap<String, String>> getJsonDataToMap() throws IOException {

		// Read JSON file to String
		String jsonContent = FileUtils.readFileToString(new File(
				"C:\\Users\\Cuong Dinh\\eclipse-workspace\\SeleniumFrameworkDesign1\\src\\test\\java\\Data\\PurchaseOrder.json"),
				StandardCharsets.UTF_8);

		// Convert jsonContent String into HashMap
		ObjectMapper mapper = new ObjectMapper();

		List<HashMap<String, String>> data = mapper.readValue(jsonContent,
				new TypeReference<List<HashMap<String, String>>>() {
				});

		return data;
	}

}
