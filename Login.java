package login;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Login {
	WebDriver driver;
	Properties prop;
	Select select;
	@BeforeTest
	public void appUrl() throws IOException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		prop = new Properties();
		File file = new File("data.properties");
		FileInputStream fis = new FileInputStream(file);
		prop.load(fis);
		driver.get(prop.getProperty("url"));
	}
	@Test(priority = 0)
	public void login() {
	WebElement email = driver.findElement(By.id("email"));
	WebElement password = driver.findElement(By.id("password"));
	email.sendKeys(prop.getProperty("email"));
	password.sendKeys(prop.getProperty("password"));
	driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
	
	
	@Test(priority = 1)
	public void task () {
		driver.findElement(By.xpath("(//div[@class='MuiListItemText-root css-tlelie-MuiListItemText-root'])[6]")).click();
		driver.findElement(By.xpath("//span[@class='MuiTypography-root MuiTypography-body1 MuiListItemText-primary css-1f1mib5-MuiTypography-root']")).click();
		driver.findElement(By.xpath("//button[normalize-space()='Create New Task']")).click();
		}
	
	@Test(priority = 2)
	public void createNewList() {
		driver.findElement(By.name("employee_id")).sendKeys("aditya123456");
		driver.findElement(By.name("title")).sendKeys("Login Test");
		driver.findElement(By.name("description")).sendKeys("Automate login to the application with selenium webdriver tool");
		
		WebElement status = driver.findElement(By.name("status"));
		select = new Select(status);
		select.selectByValue("pending");
		
		WebElement priority = driver.findElement(By.name("priority"));
		select = new Select(priority);
		select.selectByValue("low");
		
		WebElement startDate = driver.findElement(By.xpath("//input[@name='start_date']"));
		startDate.sendKeys("11-09-2024");
		
		WebElement dueDate = driver.findElement(By.xpath("//input[@name='due_date']"));
		dueDate.sendKeys("20-09-2024");
		
		driver.findElement(By.xpath("//button[@class='btn-update-task']")).click();
		
	}
	
	@AfterClass
	public void close () throws InterruptedException {
		Thread.sleep(5000);
		driver.close();
	}
}

