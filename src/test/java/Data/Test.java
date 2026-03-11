package Data;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;

public class Test {

	public static void main(String[] args) throws IOException {
		
		String jsonContent = FileUtils.readFileToString(new File("C:\\Users\\Cuong Dinh\\eclipse-workspace\\SeleniumFrameworkDesign1\\src\\test\\java\\Data\\PurchaseOrder.json"));
		
		System.out.println(jsonContent);
	}

}
