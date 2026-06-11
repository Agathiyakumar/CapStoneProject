package Automation_Test;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;

public class AutomationPage {
	
	WebDriver driver;
	//POM_Imp p=new POM_Imp(driver);
	
	 @BeforeTest
	  public void beforeTest() {
		 driver= new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://testautomationpractice.blogspot.com");
		 
	  }
	 
	 
  @Test(priority=1)
  public void Name() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.Name1();
	  
  }
  @Test(priority=2)
  public void Email() {
	  POM_Imp p=new POM_Imp(driver);
	  try {
		p.Email();
	} catch (InterruptedException e) {
		e.printStackTrace();
	}
	  
  }
  @Test(priority=3)
  public void PhoneNo() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.Phone();
  }
  @Test(priority=4)
  public void Address() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.Address();
  }
  @Test(priority=5)
  public void Gender() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.Gender();
	  }

  @Test(priority=6)
  public void Days() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.Day();
  }

  @Test(priority=7)
  public void Country() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.Country();
  }
  
  @Test(priority=8)
  public void Colour() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.Colour();
  }
  
  @Test(priority=9)
  public void Animal() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.Animal();
  }
  
  @Test(priority=10)
  public void DatePicker1() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.Date1();
  }
  @Test(priority=11)
  public void DatePicker2() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.Date2();
  }
@Test(priority=12)
  public void StartDate() throws InterruptedException {
	POM_Imp p=new POM_Imp(driver);
	 p.Date3();

}
  @Test(priority=13)
  public void DateSubmit() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.Submit();
	  	
}
  @Test(priority=14)
  public void ImageUpload() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.upload1();
  }
  
  @Test(priority=15)
  public void MultiImageUpload() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.upload2();
  }
  @Test(priority=16)
  public void Dynamic() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.Dynamic();
  }
  @Test(priority=17)
  public void Alert() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.Alerts();
  }
  @Test(priority=18)
  public void Tab() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.NewTab();
  }
  @Test(priority=19)
  public void Hover() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.Hover();
  }
  @Test(priority=20)
  public void DoubleClick() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.DoubleClick();
  }
  @Test(priority=21)
  public void DragnDrop() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.DragnDrop();
  }
  @Test(priority=22)
  public void Slider() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.Slider();
  }
  @Test(priority=23)
  public void Dropscroll() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.DropScroll();
  }
  @Test(priority=24)
  public void Link() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.Link();
  }
  @Test(priority=25)
  public void Pages() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.Page();
  }
  @Test(priority=26)
  public void Tabsearch() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.Tabsearch();
  }
  @Test(priority=27)
  public void Error401() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.ErrorPage();
  }
  @Test(priority=28)
  public void Form() throws InterruptedException {
	  POM_Imp p=new POM_Imp(driver);
	  p.Forms();
  }

  @AfterTest
  public void afterTest() {
	  driver.quit();
  }

}
