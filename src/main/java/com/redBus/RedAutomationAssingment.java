package com.redBus;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RedAutomationAssingment {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		ChromeOptions chromeoptions = new ChromeOptions();
		chromeoptions.addArguments("--start-maximized");
		WebDriver wd = new ChromeDriver(chromeoptions);
		WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(30));
		wd.get("https://redbus.in");
//		wd.manage().window().maximize();
		By sourcebuttonlocator = By.xpath("//div[contains(@class,\"srcDestWrapper\") and @role=\"button\"]");

		// Thread.sleep(2000);

		// WebElement searchbutton=
		// wait.until(ExpectedConditions.visibilityOfElementLocated(sourcebuttonlocator));
		WebElement sourcebutton = wait.until(ExpectedConditions.visibilityOfElementLocated(sourcebuttonlocator));
		sourcebutton.click();
//		WebElement searchtextbox = wd.switchTo().activeElement();
//		searchtextbox.sendKeys("mumbai");

		selectLocation(wd, wait, "Mumbai");
		selectLocation(wd, wait, "Pune");
		By searchbuttonlocator = By.xpath("//button[contains(@class,\"searchButtonWrapper\")]");
		WebElement searchlocator = wait.until(ExpectedConditions.elementToBeClickable(searchbuttonlocator));
		searchlocator.click();
		By primoloactor = By.xpath("//div[contains(text(),\"Primo Bus\")]");
		WebElement primoelement = wait.until(ExpectedConditions.elementToBeClickable(primoloactor));
		primoelement.click();
		By eveninglocator = By.xpath("//div[contains(text(),\"18:00-24:00\")]");
		WebElement eveElement = wait.until(ExpectedConditions.elementToBeClickable(eveninglocator));
		eveElement.click();
		By subtitlelocator = By.xpath("//span[contains(@class,\"subtitle\")]");
		// Thread.sleep(4000);
		WebElement subtitelement = null;

		if (wait.until(ExpectedConditions.textToBePresentInElementLocated(subtitlelocator, "buses"))) {
			subtitelement = wait.until(ExpectedConditions.visibilityOfElementLocated(subtitlelocator));
		}
		System.out.println(subtitelement.getText());

		By travellocator = By.xpath(".//div[contains(@class,\"travelsName\")]");
		By tuplelocator = By.xpath("//li[contains(@class,\"tupleWrapper\")]");
		
//		System.out.println(travelslist.size());
//		for (WebElement listoftravel : travelslist) {
//			System.out.println(listoftravel.findElement(travellocator).getText());
//		}
		JavascriptExecutor js = (JavascriptExecutor) wd;
//		WebElement elementToScroll = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(tuplelocator))
//				.get(travelslist.size() - 3);
//
//		js.executeScript("arguments[0].scrollIntoView({behavior:'smooth'})", elementToScroll);
		Thread.sleep(4000);
//		List<WebElement> newRowList = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(tuplelocator, travelslist.size()));
//		System.out.println("Total number of buses"+  newRowList.size());
//		js.executeScript("arguments[0].scrollIntoView({behavior:'smooth'})", travelslist.get(travelslist.size()-3));
		// wd.close();
		while(true) {
			
			List<WebElement> travelslist = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tuplelocator));
			List<WebElement> endoflistlocator = wd.findElements(By.xpath("//span[contains(text(),\"End of list\")]"));
			
			if(!endoflistlocator.isEmpty()) {
				break;
			}
			WebElement elementToScroll = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(tuplelocator))
					.get(travelslist.size() - 3);

			js.executeScript("arguments[0].scrollIntoView({behavior:'smooth'})", elementToScroll);
			for (WebElement listoftravel : travelslist) {
				System.out.println(listoftravel.findElement(travellocator).getText());
			//	List<WebElement> newRowList = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(tuplelocator, travelslist.size()));
				
			}
			System.out.println("Total number of buses"+  travelslist.size());
		}

	}

	public static void selectLocation(WebDriver wd, WebDriverWait wait, String locationData) {
		By suggestionbox = By.xpath("//div[contains(@class,\"suggestionsWrapper\")]");
		wait.until(ExpectedConditions.visibilityOfElementLocated(suggestionbox));
		WebElement searchtextbox = wd.switchTo().activeElement();
		searchtextbox.sendKeys(locationData);
		By searchlocator = By.xpath("//div[contains(@class,\"searchCategory\")]");
		List<WebElement> searchlist = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(searchlocator, 1));
		System.out.println(searchlist.size());
		WebElement listofcities = searchlist.get(0);
		By locatorofcities = By.xpath(".//div[contains(@class,\"listItem\")]");
		List<WebElement> locationlist = listofcities.findElements(locatorofcities);
		System.out.println(locationlist.size());
		for (WebElement city : locationlist) {

			String lname = city.getText();
			System.out.println(lname);
			if (lname.equalsIgnoreCase(locationData)) {
				city.click();
				break;
			}
		}
	}

}
