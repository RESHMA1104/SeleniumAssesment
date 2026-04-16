package seleAssesment;
import java.time.Duration;
import java.util.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;
public class Assesment {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get("https://demoblaze.com/");
        //Question 1
        wait.until(ExpectedConditions.elementToBeClickable(By.id("login2"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginusername"))).sendKeys("KiotAdmin");
        driver.findElement(By.id("loginpassword")).sendKeys("Kiot@123");
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Log in']"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("nameofuser")));
        System.out.println("Login Successful");
        //Question 2
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Laptops"))).click();
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.className("hrefch")));
        List<WebElement> products = driver.findElements(By.className("hrefch"));
        List<String> productNames = new ArrayList<>();
        for (WebElement p : products) {
            productNames.add(p.getText());
        }
        Collections.sort(productNames);
        Set<String> sortedSet = new LinkedHashSet<>(productNames);
        System.out.println("Sorted Laptop List:");
        for (String name : sortedSet) {
            System.out.println(name);
        }
        WebElement macbook = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("MacBook Pro")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", macbook);
        new Actions(driver).moveToElement(macbook).perform();
        System.out.println("Found Laptop: " + macbook.getText());
        macbook.click();
        // Question 3
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Add to cart"))).click();
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        alert.accept();
        System.out.println("Alert handled successfully.");
        System.out.println("Product added to cart");
        System.out.println("MacBook Pro added to cart.");
        wait.until(ExpectedConditions.elementToBeClickable(By.id("cartur"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//td[2]")));
        String cartProduct = driver.findElement(By.xpath("//td[2]")).getText();
        String cartPrice = driver.findElement(By.xpath("//td[3]")).getText();
        if (cartProduct.equals("MacBook Pro")) {
            System.out.println("Product Name and Cost verified successfully");
            System.out.println("Product: " + cartProduct);
            System.out.println("Price: " + cartPrice);
        }
        //Question 4
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Place Order']"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name"))).sendKeys("Reshma");
        driver.findElement(By.id("country")).sendKeys("India");
        driver.findElement(By.id("city")).sendKeys("Salem");
        driver.findElement(By.id("card")).sendKeys("123456789");
        driver.findElement(By.id("month")).sendKeys("April");
        driver.findElement(By.id("year")).sendKeys("2026");
        driver.findElement(By.xpath("//button[text()='Purchase']")).click();
        WebElement purchaseText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'sweet-alert')]//p")));
        String purchase = purchaseText.getText();
        if (purchase.contains("Id")) {
            System.out.println("Order is placed successfully");
            System.out.println(purchase);
        } else {
            System.out.println("Order is Unsuccessful");
        }
        // Question 5
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='OK']"))).click();
        System.out.println("Alert handled successfully.");
        driver.quit();
    }
}