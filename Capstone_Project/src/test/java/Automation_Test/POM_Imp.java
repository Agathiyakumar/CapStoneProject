package Automation_Test;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class POM_Imp {

	WebDriver driver;
	JavascriptExecutor js;
	WebDriverWait wait;

	public POM_Imp(WebDriver driver) {

		this.driver = driver;

	}

	// GUI Elements
	By Name = By.id("name");
	By Email = By.id("email");
	By PhoneNumber = By.id("phone");
	By Address = By.id("textarea");
	By Gender = By.id("male");
	By Day1 = By.id("sunday");
	By Day2 = By.id("monday");
	By Day3 = By.id("tuesday");
	By Day4 = By.id("wednesday");
	By Day5 = By.id("thursday");
	By Day6 = By.id("friday");
	By Day7 = By.id("saturday");
	By Country = By.id("country");
	By Color = By.id("colors");
	By Animal = By.id("animals");
	By Date1 = By.id("datepicker");
	By Date2 = By.id("txtDate");
	By Date2year = By.className("ui-datepicker-year");
	By Date2month = By.className("ui-datepicker-month");
	By StartDate = By.id("start-date");
	By EndDate = By.id("end-date");
	By SubmitDate = By.className("submit-btn");
	//File
	By SingleFile=By.id("singleFileInput");
	By MultiFile=By.id("multipleFilesInput");
	//Dynamic
	By DynamicBtn=By.name("start");
	//Tab
	By NewTab=By.xpath("//*[@id=\"HTML4\"]/div[1]/button");
	//hover
	By Hover=By.xpath("//*[@id=\"HTML3\"]/div[1]/div/button");
	//double click
	By DoubleClick=By.xpath("//*[@id=\"HTML10\"]/div[1]/button");
	//drag and drop
	By Drag=By.id("draggable");
	By Drop=By.id("droppable");
	//slider
	By Slidee=By.xpath("//*[@id=\"slider-range\"]/span[2]");
	
	//Labels and Links
	By Dscroll=By.xpath("//*[@id=\"comboBox\"]");
	By DscrollElement=By.xpath("//*[@id=\"dropdown\"]/div[22]");
	By LinkClick=By.cssSelector("a[href=\"https://www.apple.com/\"]");
	//Paginations
	By page1=By.xpath("//*[@id=\"pagination\"]/li[2]/a");
	By page2=By.xpath("//*[@id=\"pagination\"]/li[3]/a");
	By page3=By.xpath("//*[@id=\"pagination\"]/li[4]/a");
	By c1=By.xpath("//*[@id=\"productTable\"]/tbody/tr[1]/td[4]/input");
	By c2=By.xpath("//*[@id=\"productTable\"]/tbody/tr[4]/td[4]/input");
	By c3=By.xpath("//*[@id=\"productTable\"]/tbody/tr[2]/td[4]/input");
	By c4=By.xpath("//*[@id=\"productTable\"]/tbody/tr[5]/td[4]/input");
	By c5=By.xpath("//*[@id=\"productTable\"]/tbody/tr[3]/td[4]/input");
	By c6=By.xpath("//*[@id=\"productTable\"]/tbody/tr[4]/td[4]/input");
	//Broken Links
	By Error401=By.cssSelector("a[href=\"http://www.deadlinkcity.com/error-page.asp?e=401\"]");
	By Error503=By.cssSelector("a[href=\"http://www.deadlinkcity.com/error-page.asp?e=503\"]");
	//Form
	By Element1=By.id("input1");
	By Element2=By.id("input2");
	By Element3=By.id("input3");
	By Submitbtn1=By.id("btn1");
	By Submitbtn2=By.id("btn2");
	By Submitbtn3=By.id("btn3");
	
	public void Name1() throws InterruptedException {

		wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement firstname = wait.until(ExpectedConditions.elementToBeClickable(Name));

		firstname.click();

		firstname.sendKeys("Agathi");
		
		System.out.println("Firstname entered successfully");
	}
	
	public void Email() throws InterruptedException {
		
		js = (JavascriptExecutor) driver;

		js.executeScript("window.scrollBy(0,300)");

		Thread.sleep(3000);

		WebElement email = driver.findElement(Email);
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.elementToBeClickable(Email));

		email.click();

		email.sendKeys("agathi@gmail.com");
		
		System.out.println("Email entered successfully");
	}
	
	public void Phone() throws InterruptedException {

		WebElement phonenumber = driver.findElement(PhoneNumber);

		phonenumber.click();

		Thread.sleep(2000);

		phonenumber.sendKeys("9090909090");
		
		System.out.println("Mobilenumber entered successfully");
	}
	
	public void Address() throws InterruptedException {
		WebElement addres = driver.findElement(Address);

		addres.click();

		Thread.sleep(2000);

		addres.sendKeys("Inida,TamilNadu");
		
		System.out.println("Address entered successfully");

		Thread.sleep(2000);
	}
	
	public void Gender() throws InterruptedException {

		js = (JavascriptExecutor) driver;

		js.executeScript("window.scrollBy(0,900)");

		driver.findElement(Gender).click();

		Thread.sleep(2000);
	}
	
	public void Day() throws InterruptedException {
		driver.findElement(Day1).click();

		Thread.sleep(1000);


		driver.findElement(Day2).click();

		Thread.sleep(1000);


		driver.findElement(Day3).click();

		Thread.sleep(1000);

		driver.findElement(Day4).click();

		Thread.sleep(1000);

		driver.findElement(Day5).click();

		Thread.sleep(1000);

		driver.findElement(Day6).click();

		Thread.sleep(1000);

		driver.findElement(Day7).click();
		
		System.out.println("Weekday checkbox clicked");

		Thread.sleep(1000);
	}
	
	public void Country() throws InterruptedException {

		WebElement selectcountry = driver.findElement(Country);

		selectcountry.click();

		Thread.sleep(1000);

		Select s = new Select(selectcountry);

		s.selectByVisibleText("India");
		
		System.out.println("Country Selected successfully");

		Thread.sleep(2000);
	}
	
	public void Colour() throws InterruptedException {

		WebElement selectcolor = driver.findElement(Color);

		selectcolor.click();

		Thread.sleep(2000);

		Select color = new Select(selectcolor);

		color.selectByVisibleText("White");
		
		System.out.println("Colors Selected successfully");
	}
	
	public void Animal() throws InterruptedException {
		WebElement selectsortedList = driver.findElement(Animal);

		selectsortedList.click();

		Thread.sleep(1000);

		Select sortedlist = new Select(selectsortedList);

		sortedlist.selectByVisibleText("Rabbit");
		
		System.out.println("Animals Selected successfully");

		Thread.sleep(2000);
	}
	
	public void Date1() throws InterruptedException {

		js = (JavascriptExecutor) driver;

		js.executeScript("window.scrollBy(0,300)");

		Thread.sleep(2000);

		WebElement firstdate = driver.findElement(Date1);

		Thread.sleep(2000);

		firstdate.sendKeys("07/16/2026");

		Thread.sleep(2000);
		
		System.out.println("Firstdate entered successfully");
		
		driver.findElement(Date1).sendKeys(Keys.ENTER);
	}
	
	public void Date2() throws InterruptedException {
		
		 WebElement seconddate=driver.findElement(Date2); 
		  
		 seconddate.click();
		  
		  Thread.sleep(2000);
		  
		  WebElement year=driver.findElement(Date2year);
		  
		  Select y=new Select(year);
		  
		  y.selectByVisibleText("2026");
		  
		  Thread.sleep(2000);
		  
		  WebElement month=driver.findElement(Date2month);
		  
		  Select m=new Select(month);
		 
		  m.selectByVisibleText("Oct");
		  
		  Thread.sleep(2000);
		  
		  driver.findElement(By.xpath("//a[text()='15']")).click();
		  
		  System.out.println("Second date entered successfully");
		  
		  Thread.sleep(2000);
	}
	
	public void Date3() throws InterruptedException {

		WebElement thirdstartdate = driver.findElement(StartDate);
		thirdstartdate.sendKeys("11-06-2026");

		Thread.sleep(2000);

		driver.findElement(EndDate).sendKeys("25-06-2026");
		
		System.out.println("Thirddate entered successfully");

		Thread.sleep(2000);
	}
	
	public void Submit() throws InterruptedException {

		driver.findElement(SubmitDate).click();
		
		System.out.println("Submit button successfully");

		Thread.sleep(2000);

	}
	
	public void upload1() throws InterruptedException {
		
		js=(JavascriptExecutor)driver;
		
		js.executeScript("window.scrollBy(0,600)");
		
		Thread.sleep(2000);
		
		WebElement singlefile=driver.findElement(SingleFile);
		
		singlefile.sendKeys("C:\\Users\\HARISH\\Downloads\\Screenshot 2026-05-26 171512.png");
		
		System.out.println("Single File Uploaded Successfully");
		
		Thread.sleep(2000);
	}
	public void upload2() throws InterruptedException {
		
		WebElement multiplefiles=driver.findElement(MultiFile);
		
		multiplefiles.sendKeys("C:\\Users\\HARISH\\Downloads\\Screenshot 2026-05-26 215106.png");
		multiplefiles.sendKeys("C:\\Users\\HARISH\\Downloads\\Screenshot 2026-05-26 171512.png");

		System.out.println("Multiple File Uploaded Successfully");
		
		Thread.sleep(2000);
	}
	public void Tabsearch() throws InterruptedException {
		WebElement ser=driver.findElement(By.id("Wikipedia1_wikipedia-search-input"));
		ser.click();
		ser.sendKeys("Phone");
		ser.sendKeys(Keys.ENTER);
		Thread.sleep(2000);
	}
	
	public void Dynamic() throws InterruptedException {
		
        js=(JavascriptExecutor)driver;
		
		js.executeScript("window.scrollBy(0,200)");
		
		driver.findElement(DynamicBtn).click();
		Thread.sleep(2000);
		driver.findElement(By.name("stop")).click();
		
		System.out.println("Dynamic Start Button Successfully");
		
		Thread.sleep(2000);
		
	}
	
	public void Alerts() throws InterruptedException {
		
		driver.findElement(By.id("alertBtn")).click();
		
		Alert al=driver.switchTo().alert();
		
		Thread.sleep(2000);
		
		al.accept();
		
		System.out.println("Simple alert Accepted");
		
		driver.findElement(By.id("confirmBtn")).click();
		
		Thread.sleep(2000);
		
		al.dismiss();
		
		System.out.println("Confirmation alert dismissed");
		
		driver.findElement(By.id("promptBtn")).click();
		
		Alert s=driver.switchTo().alert();
		
		Thread.sleep(2000);
		
		s.accept();
		
		System.out.println("Prompt alert Accepted");
		
		Thread.sleep(2000);
		
	}
	
	public void NewTab() throws InterruptedException {
		
		js=(JavascriptExecutor)driver;
		
		js.executeScript("window.scrollBy(0,300)");
		
		String oldwindow=driver.getWindowHandle();
		
		driver.findElement(NewTab).click();
		
		Thread.sleep(2000);
		
		Set<String> newwindow=driver.getWindowHandles();
		
		for(String window:newwindow) {
			
			if(!window.equals(oldwindow)) {
				
				driver.switchTo().window(window);
			}
		}
	
	driver.close();
	
	driver.switchTo().window(oldwindow);
	
	Thread.sleep(2000);
	
	System.out.println("Window successfully Handled");
	
	}
	
	public void Hover() throws InterruptedException {
		
     js=(JavascriptExecutor)driver;
		
		js.executeScript("window.scrollBy(0,500)");
		
		WebElement moveto=driver.findElement(Hover);
		
		Actions a=new Actions(driver);
		
		a.moveToElement(moveto).perform();
		
		System.out.println("Moving pointer to the element is successful");
		
		Thread.sleep(2000);
		
	}
	
	public void DoubleClick() throws InterruptedException {
		WebElement dc=driver.findElement(DoubleClick);
		Actions ac=new Actions(driver);
		ac.doubleClick(dc).perform();
		Thread.sleep(2000);
	}
	
	public void DragnDrop() throws InterruptedException {
		WebElement source = driver.findElement(Drag);
        WebElement target = driver.findElement(Drop);
        Actions ac = new Actions(driver);
        ac.dragAndDrop(source, target).perform();
        Thread.sleep(2000);
	}
	public void Slider() throws InterruptedException {
		WebElement Slide=driver.findElement(Slidee);
		Actions Slideaction=new Actions(driver);
		Slideaction.dragAndDropBy(Slide,0,0).perform();
		Thread.sleep(2000);
		}
	public void DropScroll() throws InterruptedException {
		WebElement dropscroll=driver.findElement(Dscroll);
		dropscroll.click();
		Thread.sleep(2000);
		driver.findElement(DscrollElement).click();
		Thread.sleep(2000);
		
	}
	public void Link() throws InterruptedException {
		WebElement link=driver.findElement(LinkClick);
		link.click();
		Thread.sleep(3000);
		driver.navigate().back();
		Thread.sleep(2000);
	}
	public void Page() throws InterruptedException {
		driver.findElement(page1).click();
		Thread.sleep(2000);
		driver.findElement(c1).click();
		Thread.sleep(2000);
		driver.findElement(c2).click();
		Thread.sleep(2000);
		
		driver.findElement(page2).click();
		Thread.sleep(2000);
		driver.findElement(c3).click();
		Thread.sleep(2000);
		driver.findElement(c4).click();
		Thread.sleep(2000);
		
		
		driver.findElement(page3).click();
		Thread.sleep(2000);
		driver.findElement(c5).click();
		Thread.sleep(2000);
		driver.findElement(c6).click();
		Thread.sleep(2000);
	}
	public void ErrorPage() throws InterruptedException {
		driver.findElement(Error401).click();
		String Errormsg=driver.getTitle();
		System.out.println("Error: "+Errormsg);
		Thread.sleep(2000);
		driver.navigate().back();
		WebElement err=driver.findElement(Error503);
		err.click();
		String Errormsg1=driver.getPageSource();
		System.out.println("Error in Text: "+Errormsg1);
		Thread.sleep(2000);
		driver.navigate().back();
	}
	public void Forms() throws InterruptedException {
		js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,3200)");
		
		WebElement Forminput1=driver.findElement(Element1);
		Forminput1.click();
		Forminput1.sendKeys("Agathi validating the form:1 input");
		Thread.sleep(2000);
		driver.findElement(Submitbtn1).click();
		Thread.sleep(2000);
		
		WebElement Forminput2=driver.findElement(Element2);
		Forminput2.click();
		Forminput2.sendKeys("Agathi validating the form:2 input");
		Thread.sleep(2000);
		driver.findElement(Submitbtn2).click();
		Thread.sleep(2000);
		
		WebElement Forminput3=driver.findElement(Element3);
		Forminput3.click();
		Forminput3.sendKeys("Agathi validating the form:3 input");
		Thread.sleep(2000);
		driver.findElement(Submitbtn3).click();
		Thread.sleep(2000);
	}


}