package register;


import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Registration {
	private WebDriver driver;
	private Properties prop;
	private FileInputStream fis;
	private XSSFWorkbook wb;
	private XSSFSheet sheet;

//	@BeforeClass
	public void url() throws IOException {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		prop = new Properties();
		File file = new File("data.properties");
		FileInputStream fis = new FileInputStream(file);
		prop.load(fis);
		driver.get(prop.getProperty("url"));
	}
	@Test (priority = 0)
	public void readDataFromXlSheet () throws IOException  {
		File file = new File("C:\\Users\\Admin\\OneDrive\\Documents\\Automation_Data\\Book1.xlsx");
		 fis = new FileInputStream(file);
		 wb = new XSSFWorkbook(fis);
		 sheet = wb.getSheetAt(0);
//		 String name = sheet.getRow(5).getCell(2).getStringCellValue();
//		System.out.println("xl sheet Names = " +name);
		
		int rowCount = sheet.getPhysicalNumberOfRows();
		for (int i=0; i<rowCount; i++ ) {
			XSSFRow row = sheet.getRow(i);
			
			int cellCount = row.getPhysicalNumberOfCells();
			for(int j=0; j<cellCount; j++) {
				XSSFCell cell = row.getCell(j);
				String cellValues = getCellValue(cell);
				System.out.print("||"+cellValues); 
			}
			System.out.println();
		}
		wb.close();
		fis.close();
	}
	@Test(priority = 1)
	public static String getCellValue (XSSFCell cell) {
		switch (cell.getCellType()) {
		case NUMERIC:
			return String.valueOf(cell.getNumericCellValue());
		case BOOLEAN:
			return String.valueOf(cell.getBooleanCellValue());
		case STRING:
			return cell.getStringCellValue();
		default:
			return cell.getStringCellValue();
		}
		
	}
//	@AfterClass
	void close() {
		driver.close();
	}
}
