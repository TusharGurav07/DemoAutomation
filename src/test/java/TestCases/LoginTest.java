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
		// TODO Auto-generated method stub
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
       
       System.out.println("Test Case Done");
       
       
       
       
		

	}

}
