package TestCases;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LoginTest {



	public static void main(String[] args) {


		WebDriver driver=new ChromeDriver();
       driver.get("https://automationexercise.com/");
       driver.manage().window().maximize();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); 
      // WebElement signup=driver.findElement(By.xpath("//ul[@class=\"nav navbar-nav\"]/li[4]"));
      // signup.click();
       List<WebElement>allMenu=driver.findElements(By.xpath("//ul[@class=\"nav navbar-nav\"]/li"));	
       System.out.println(allMenu.size());
       for(int i=0;i<allMenu.size();i++)
       {
    	   
    	   WebElement menu=allMenu.get(i);
    	   String name=menu.getText();
    	   
    	   if(name.equals("Signup / Login"))
    	   {
    		   menu.click();
    		   break;
    	   }
       }
       //name
       WebElement name=driver.findElement(By.xpath("//input[@placeholder=\"Name\"]"));
       name.sendKeys("Tush");
       
       //Email
       WebElement email=driver.findElement(By.xpath("//input[@data-qa=\"signup-email\"]"));
       email.sendKeys("guravtushar7412@gmail.com");
       
       //Button
       driver.findElement(By.xpath("//button[@data-qa=\"signup-button\"]")).click();
       
       //Gender
       WebElement mr=driver.findElement(By.id("uniform-id_gender1"));
       System.out.println(mr.isDisplayed());
       if(!mr.isSelected()) {
    	   mr.click();
       }
       
       //Password
       driver.findElement(By.id("password")).sendKeys("Tushar@123");
       
       //DOB
       driver.findElement(By.id("days")).sendKeys("28"); //Days
       
       //Month
       WebElement month=driver.findElement(By.id("months"));
       Select s=new Select(month);
       s.selectByVisibleText("June");
       
       //Year
       WebElement year=driver.findElement(By.id("years"));
       Select s1=new Select(year);
       s1.selectByValue("2003");
       
       //CheckBoxs
       driver.findElement(By.id("newsletter")).click();
       driver.findElement(By.id("optin")).click();
      
       //Address Information
       driver.findElement(By.id("first_name")).sendKeys("Tushar");
       driver.findElement(By.id("last_name")).sendKeys("Gurav");
       driver.findElement(By.id("company")).sendKeys("Cognizant");
       
       driver.findElement(By.id("address1")).sendKeys("Pune");
       driver.findElement(By.id("address2")).sendKeys("Maharashtra");
       
       WebElement country=driver.findElement(By.id("country"));
       Select s2=new Select(country);
       s2.selectByVisibleText("India");
       
       driver.findElement(By.id("state")).sendKeys("");
       driver.findElement(By.id("city")).sendKeys("Pune");
       driver.findElement(By.id("zipcode")).sendKeys("41****");
       driver.findElement(By.id("mobile_number")).sendKeys("8767339747");
       
       driver.findElement(By.xpath("//button[@data-qa=\"create-account\"]")).click();
       
       //Continue
       driver.findElement(By.xpath("//a[@data-qa=\"continue-button\"]")).click();
       
       System.out.println("Register Succesfully..");
       
       
		

	}

}
