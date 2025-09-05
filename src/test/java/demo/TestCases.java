package demo;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.logging.Level;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */

    

    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
    }

    @Test
    public void testCase01() throws InterruptedException {
    System.out.println("Start Test Case: Test Case 01");
    driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
    WebElement nameInput = wait.until( ExpectedConditions.visibilityOfElementLocated( By.xpath("//input[contains(@class,'whsOnd')][1]")));
    nameInput.clear();
    nameInput.sendKeys("Crio Learner");
    String enteredName = nameInput.getAttribute("value");
    System.out.println("Entered Name: " + enteredName);
    // WebElement phraseInput = driver.findElement(By.xpath("//textarea")); 
    // phraseInput.sendKeys("I Want to become a QA Engineer!");
    WebElement phraseInput = wait.until(
    ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea")));
    phraseInput.clear();
    phraseInput.sendKeys("I want to be the best QA Engineer!1757065414");
    String enteredPhrase = phraseInput.getAttribute("value");
    System.out.println("Entered Phrase: " + enteredPhrase);
    WebElement HourInput = driver.findElement(By.xpath("//input[@type='text' and contains(@aria-label, 'Hour')]"));
    WebElement MinuteInput = driver.findElement(By.xpath("//input[@type='text' and contains(@aria-label, 'Minute')]"));
    HourInput.sendKeys("07");
    MinuteInput.sendKeys("30");
    WebElement experienceRadio = driver.findElement(By.xpath("//div[@class=\"SG0AAe\"]/div[3]"));
    experienceRadio.click();
    List<WebElement> checkboxes = driver.findElements(By.xpath("//div[@class=\"eBFwI\"]"));
    for(WebElement checkbox : checkboxes){
    String label = checkbox.getText().trim();
    if(label.equals("Java") || label.equals("Selenium") || label.equals("TestNG")) {
        checkbox.click();
    }
    }
    WebDriverWait waits = new WebDriverWait(driver, Duration.ofSeconds(10));

    WebElement dropdown = waits.until(ExpectedConditions.elementToBeClickable(
    By.xpath("//div[@role='option']")));
    dropdown.click();

    WebElement option = waits.until(ExpectedConditions.elementToBeClickable(
    By.xpath("//div[@role='option']//span[text()='Mr']")));
    option.click();
    Thread.sleep(5000); 

    
    LocalDate today = LocalDate.now();
    LocalDate sevenDaysAgo = today.minusDays(7);

    String formattedDate = sevenDaysAgo.format(DateTimeFormatter.ofPattern("MM/dd/yyyy"));

    WebElement dateInput = driver.findElement(By.xpath("//input[@type='date']"));
    dateInput.sendKeys(formattedDate);
    
    WebElement submitBtn = driver.findElement(By.xpath("//span[text()='Submit']"));
    submitBtn.click();
    Thread.sleep(5000); 

    WebElement confirmationMsg = wait.until(
    ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(normalize-space(text()), 'Thanks for your response')]")));
        System.out.println("Confirmation: " + confirmationMsg.getText());
    System.out.println("End Test Case: Test Case 01");
    } 

    // @Test 
    // public void testCase02() {
    //     System.out.println("Start Test Case: Test Case 02");
    //     driver.get("https://www.amazon.in");
    //     driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Laptop");
    //     driver.findElement(By.id("nav-search-submit-button")).click();
    //     System.out.println("Text : Laptop");
    //     System.out.println("End Test Case: Test Case 02");
    // }
    // Exisiting Code.....
    // @Test
    // public void testCase03(){
    //     System.out.println("Start Test Case: Test Case 03");
    //     driver.get("https://www.amazon.in/electronics/b/?ie=UTF8&node=976419031&ref_=nav_cs_electronics");
    //     String currenturl = driver.getCurrentUrl();
    //     System.out.println("Current URL is: " + currenturl);
    //     System.out.println("End Test Case: Test Case 03");
    // }
    
    @AfterTest
    public void endTest() throws InterruptedException
    {
        Thread.sleep(5000);
        driver.quit();

    }
}
