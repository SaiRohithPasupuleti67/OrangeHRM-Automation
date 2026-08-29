package com.orangehrm.OrangeHRM_Automation;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OrangeHRMLoginTest {

	@Test
	public void validLoginTest() {

	    WebDriver driver = new ChromeDriver();

	    driver.get("https://opensource-demo.orangehrmlive.com/");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.name("username"))).sendKeys("Admin");

	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.name("password"))).sendKeys("admin123");

	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.cssSelector("button[type='submit']"))).click();

	    wait.until(ExpectedConditions.urlContains("/dashboard"));

	    Assert.assertTrue(driver.getCurrentUrl().contains("/dashboard"));

	    driver.quit();
	}
	
	@Test
	public void invalidLoginTest() {

	    WebDriver driver = new ChromeDriver();

	    driver.get("https://opensource-demo.orangehrmlive.com/");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.name("username"))).sendKeys("invalid_user");

	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.name("password"))).sendKeys("invalid_password");

	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.cssSelector("button[type='submit']"))).click();

	    String errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.cssSelector(".oxd-alert-content-text"))).getText();

	    Assert.assertTrue(errorMessage.contains("Invalid credentials"));

	    driver.quit();
	}
	
	@Test
	public void blankUsernameTest() {

	    WebDriver driver = new ChromeDriver();

	    driver.get("https://opensource-demo.orangehrmlive.com/");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Leave username blank
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.name("password"))).sendKeys("admin123");

	    // Click Login
	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.cssSelector("button[type='submit']"))).click();

	    // Verify validation message
	    WebElement errorMessage = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//*[contains(normalize-space(),'Required')]")));

	    Assert.assertTrue(errorMessage.isDisplayed());

	    driver.quit();
	}
	
	@Test
	public void blankPasswordTest() {

	    WebDriver driver = new ChromeDriver();

	    driver.get("https://opensource-demo.orangehrmlive.com/");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Enter username
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.name("username"))).sendKeys("Admin");

	    // Leave password blank

	    // Click Login
	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.cssSelector("button[type='submit']"))).click();

	    // Verify validation message
	    WebElement errorMessage = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//*[contains(normalize-space(),'Required')]")));

	    Assert.assertTrue(errorMessage.isDisplayed());

	    driver.quit();
	}
	
	@Test
	public void dashboardDisplayedTest() {

	    WebDriver driver = new ChromeDriver();

	    driver.get("https://opensource-demo.orangehrmlive.com/");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.name("username"))).sendKeys("Admin");

	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.name("password"))).sendKeys("admin123");

	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.cssSelector("button[type='submit']"))).click();

	    WebElement dashboardText = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//h6[text()='Dashboard']")));

	    Assert.assertTrue(dashboardText.isDisplayed());

	    driver.quit();
	}
	
	@Test
	public void employeeListPageTest() {

	    WebDriver driver = new ChromeDriver();

	    driver.get("https://opensource-demo.orangehrmlive.com/");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Login
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.name("username"))).sendKeys("Admin");

	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.name("password"))).sendKeys("admin123");

	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.cssSelector("button[type='submit']"))).click();

	    // Open PIM
	    WebElement pimMenu = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                    By.cssSelector("a[href='/web/index.php/pim/viewPimModule']")));

	    pimMenu.click();

	    // Verify Employee List page
	    WebElement employeeList = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//a[normalize-space()='Employee List']")));

	    Assert.assertTrue(employeeList.isDisplayed());

	    driver.quit();
	}
	
	@Test
	public void employeeSearchTest() {

	    WebDriver driver = new ChromeDriver();

	    driver.get("https://opensource-demo.orangehrmlive.com/");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Login
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.name("username"))).sendKeys("Admin");

	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.name("password"))).sendKeys("admin123");

	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.cssSelector("button[type='submit']"))).click();

	    // Open PIM
	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//span[text()='PIM']"))).click();

	    // Enter employee name
	    WebElement employeeName = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//label[text()='Employee Name']/../..//input")));

	    employeeName.sendKeys("Emily");

	    // Search
	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//button[normalize-space()='Search']"))).click();

	    // Verify search result
	    WebElement result = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//div[@role='row']//div[contains(text(),'Emily')]")));

	    Assert.assertTrue(result.isDisplayed());

	    driver.quit();
	}
	
	
	
	@Test
	public void employeeNotFoundTest() {

	    WebDriver driver = new ChromeDriver();

	    driver.get("https://opensource-demo.orangehrmlive.com/");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Login
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.name("username"))).sendKeys("Admin");

	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.name("password"))).sendKeys("admin123");

	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.cssSelector("button[type='submit']"))).click();

	    // Open PIM
	    WebElement pimMenu = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                    By.cssSelector("a[href='/web/index.php/pim/viewPimModule']")));

	    pimMenu.click();

	    // Enter a name that should not exist
	    WebElement employeeName = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//label[normalize-space()='Employee Name']/../..//input")));

	    employeeName.sendKeys("ZZZ_NoEmployee");

	    // Click Search
	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//button[normalize-space()='Search']"))).click();

	    // Verify no result
	    WebElement noRecords = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//*[normalize-space()='No Records Found']")));

	    Assert.assertTrue(noRecords.isDisplayed());

	    driver.quit();
	}
	
	@Test
	public void addEmployeeTest() {

	    WebDriver driver = new ChromeDriver();

	    driver.get("https://opensource-demo.orangehrmlive.com/");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Login
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.name("username"))).sendKeys("Admin");

	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.name("password"))).sendKeys("admin123");

	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.cssSelector("button[type='submit']"))).click();

	    // Open PIM
	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//span[text()='PIM']"))).click();

	    // Click Add
	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//button[normalize-space()='Add']"))).click();

	    // Enter employee information
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.name("firstName"))).sendKeys("Test");

	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.name("middleName"))).sendKeys("Automation");

	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.name("lastName"))).sendKeys("Employee");

	    // Save
	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.xpath("//button[normalize-space()='Save']"))).click();

	    // Verify employee details page
	    WebElement personalDetails = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//h6[text()='Personal Details']")));

	    Assert.assertTrue(personalDetails.isDisplayed());

	    driver.quit();
	}
	
	@Test
	public void leavePageTest() {

	    WebDriver driver = new ChromeDriver();

	    driver.get("https://opensource-demo.orangehrmlive.com/");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Login
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.name("username"))).sendKeys("Admin");

	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.name("password"))).sendKeys("admin123");

	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.cssSelector("button[type='submit']"))).click();

	    // Open Leave
	    WebElement leaveMenu = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                    By.xpath("//a[contains(@href,'/leave/')]")));

	    leaveMenu.click();

	    // Verify Leave page
	    WebElement leaveTitle = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.xpath("//h6[normalize-space()='Leave']")));

	    Assert.assertTrue(leaveTitle.isDisplayed());

	    driver.quit();
	}
	
	@Test
	public void logoutTest() {

	    WebDriver driver = new ChromeDriver();

	    driver.get("https://opensource-demo.orangehrmlive.com/");

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    // Login
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.name("username"))).sendKeys("Admin");

	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	            By.name("password"))).sendKeys("admin123");

	    wait.until(ExpectedConditions.elementToBeClickable(
	            By.cssSelector("button[type='submit']"))).click();

	    // Open user menu
	    WebElement userMenu = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                    By.cssSelector(".oxd-userdropdown-tab")));

	    userMenu.click();

	    // Click Logout
	    WebElement logout = wait.until(
	            ExpectedConditions.elementToBeClickable(
	                    By.xpath("//a[normalize-space()='Logout']")));

	    logout.click();

	    // Verify login page
	    WebElement loginButton = wait.until(
	            ExpectedConditions.visibilityOfElementLocated(
	                    By.cssSelector("button[type='submit']")));

	    Assert.assertTrue(loginButton.isDisplayed());

	    driver.quit();
	}
	
	
}
