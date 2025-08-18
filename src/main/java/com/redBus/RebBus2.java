package com.redBus;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RebBus2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ChromeOptions chromeoptions = new ChromeOptions();
		chromeoptions.addArguments("--start-maximized");
		WebDriver wd = new ChromeDriver(chromeoptions);
		WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(30));
		wd.get("https://redbus.in");
		By linklocator = By.tagName("a");
		List<WebElement> linelement = wd.findElements(linklocator);
		System.out.println(linelement.size());
		
		for(WebElement linevar :linelement) {
			
			
			System.out.println(linevar.getText());
		}
	}

}
