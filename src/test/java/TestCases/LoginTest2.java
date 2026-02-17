package TestCases;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest2 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://automationexercise.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath("//ul[@class=\"nav navbar-nav\"]/li[4]")).click();
		
		
		  // Locate email field
        WebElement email = driver.findElement(By.xpath("//input[@data-qa='login-email']")); 
        email.sendKeys("guravtushar7412@gmail.com");
        
        WebElement Pass=driver.findElement(By.xpath("//input[@data-qa='login-password']"));
        Pass.sendKeys("Tushar@123");
        
        // Click submit without entering data
        driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();
        
        
     // Get validation message
        String message = Pass.getAttribute("validationMessage");
        System.out.println(message);
        
        if(message.equals("Please fill out this field."))
        {
        	System.out.println(" validate pass");
        }
        else
        {
        	System.out.println("validation faild");
        }
	}
}