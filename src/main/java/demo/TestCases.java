package demo;

import java.util.concurrent.TimeUnit;
import java.util.List;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import java.util.logging.Level;
import io.github.bonigarcia.wdm.WebDriverManager;
// import org.junit.Assert;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import java.util.ArrayList;

public class TestCases {
    ChromeDriver driver;
    public TestCases()
    {
        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        // Set log level and type
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        // Set path for log file
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        // Set browser to maximize and wait
        driver.manage().window().maximize();
        // driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest() 
    {
        System.out.println("End Test: TestCases");

        // driver.close();
        driver.quit();

    }

    
    public  void testCase01(){
        System.out.println("Start Test case: testCase01");
        driver.get("https://leetcode.com/");

        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));

        try{wait.until(ExpectedConditions.urlContains("leetcode"));
        }catch (Exception e){
            throw new RuntimeException("URL doesn't contain LeetCode "+ e.getMessage());
            
        }
     System.out.println("The URL of the Leetcode homepage contains 'leetcode'");
    System.out.println("end Test case: testCase01");
    }

 public void testCase02() throws InterruptedException{
    System.out.println("start Test case: testCase02");

    driver.get("https://leetcode.com/");

    WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));

    wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.partialLinkText("View Questions")))).click();

    try{
        wait.until(ExpectedConditions.urlContains("problemset"));
    } catch(TimeoutException e){
        throw new RuntimeException("URL doesn't contains 'problemset' "+e.getMessage());
    }

    List<WebElement> questions= wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("(//div[@class='ellipsis line-clamp-1'])[position() >1 and position() <=6]")));

    ArrayList<String> que=new ArrayList<>();
    for(int i=0; i<questions.size(); i++){
        System.out.println(questions.get(i).getText());
        que.add(questions.get(i).getText());
    }



    for(int i=0; i<que.size(); i++){

         wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='ellipsis line-clamp-1' and text()='"+que.get(i)+"']"))).click();

        
         try{
            wait.until(ExpectedConditions.titleContains(que.get(i).substring(que.get(i).indexOf('.')+2)));
         } catch(TimeoutException e){
            throw new RuntimeException("Title is not match for "+que.get(i)+" "+e.getMessage());
         }
         driver.navigate().back();

        


    }

    System.out.println("The correct details of the problems are obtained and verified.");
      System.out.println("end Test case: testCase02");

    //   driver.close();

 }

 public void testCase03() throws InterruptedException{

          System.out.println("start Test case: testCase03");
    Thread.sleep(5000);
   
   driver.get("https://leetcode.com/");



   WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));

  wait.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText("View Questions"))).click();


       
  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='ellipsis line-clamp-1'])[position()=2]"))).click();

  wait.until(ExpectedConditions.urlContains("two-sum"));


  System.out.println("The URL of the problem contains 'two-sum'");

      System.out.println("end Test case: testCase03");

 }


 public void testCase04(){

     System.out.println("start Test case: testCase04");

   driver.get("https://leetcode.com/");

   WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));

  wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.partialLinkText("View Questions")))).click();
       
  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//div[@class='ellipsis line-clamp-1'])[position()=2]"))).click();

  wait.until(ExpectedConditions.urlContains("two-sum"));


   WebElement submission_tab=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[contains(@class,'whitespace-nowrap') and text()='Submissions'])[2]")));

  submission_tab.click();

 wait.until(ExpectedConditions.textToBePresentInElementLocated(By.xpath("//a[text()='Register or Log in']"),"Register or Log in"));

 try{wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Register or Log in']")));
 }catch(TimeoutException e){
    throw new RuntimeException("'Register or Login' message is not displayed "+e.getMessage());
 }
System.out.println("The message 'Register or Login' is displayed when you click on the submissions tab.");

System.out.println("end Test case: testCase04");
}

}
