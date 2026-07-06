import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class Examples {

    WebDriver driver;
    WebDriverWait wait;

    @Before
    public void setup(){
        System.setProperty("webdriver.chrome.driver","src/test/resources/chromedriver.exe");
            driver = new ChromeDriver();
        driver.get("https://www.google.com/");
        driver.manage().window().maximize();
        //Explicit weight
         wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }


    @Test
    public void validateTitle(){
        String title = driver.getTitle();
        Assert.assertTrue(title.equals("Swag Labs"));
    }


    @Test
    public void validateLogin() {

        driver.findElement(By.id("user-name")).clear();

        driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");

        driver.findElement(By.id("password")).clear();

        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");

        String btnText = driver.findElement(By.id("login-button"))
                .getAttribute("value");

        Assert.assertEquals("Login", btnText);

        driver.findElement(By.id("login-button")).click();

        String url = driver.getCurrentUrl();

        Assert.assertEquals(
                "https://www.saucedemo.com/inventory.html",
                url
        );

    }

    @Test
    public void selectValues(){
        validateLogin();
        WebElement element = driver.findElement(By.xpath("//select[@class='product_sort_container']"));
        Select select = new Select(element);
        //select.selectByValue("za");
        select.selectByIndex(3);
        if (select.isMultiple()){
            System.out.println("maamla theek nhi hai");
        }
        else {
            System.out.println("Maamla theek hai");
        }
    }

    @Test
    public void selectMultipleValues(){
        driver.navigate().to("https://only-testing-blog.blogspot.com/2014/01/textbox.html");
        WebElement element = driver.findElement(By.name("FromLB"));
        Select select = new Select(element);
        if (select.isMultiple()){
            System.out.println("maamla theek  hai");
        }
        else {
            System.out.println("Maamla theek nhi hai");
        }
    }

    @Test
    public void useXPathMethods() {
        //driver.findElement(By.xpath("//input[contains(@id, 'user')]")).sendKeys("standard_user");
        //driver.findElement(By.xpath("//input[starts-with(@id,'user')")).sendKeys("standard_user");
        driver.findElement(By.xpath("//input[@id = 'user-name' and @name ='user-name']")).sendKeys("standard_user");
    }

    @Test
    public void CheckingExplicitWaitMethod(){
        driver.findElement(By.xpath("//*[@id=\"APjFqb\"]")).sendKeys("demoqa" + Keys.ENTER);
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//h3[contains(text(),'demosite')]/..")));
        link.click();
    }

    @After
    public void Close(){
       //driver.quit();
    }


    public static void main(String[] args) {




    }

}
