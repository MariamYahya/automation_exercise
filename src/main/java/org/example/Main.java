package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.navigate().to("https://automationexercise.com/");
        driver.manage().window().maximize();
        /*
        driver.findElement(By.xpath("//*[@id=\"susbscribe_email\"]")).sendKeys("susbscribe_email");
        driver.findElement(By.xpath("//*[@id=\"subscribe\"]")).click();

         */
        //driver.findElement(By.id("susbscribe_email")).sendKeys("mariam334@gmil.com");
        //driver.findElement(By.id("subscribe")).click();
        driver.findElement(By.linkText("Signup / Login")).click();
        driver.findElement(By.xpath("//input[@data-qa=\"signup-email\"]")).sendKeys("mariam444@gmail.com");
        driver.findElement(By.xpath("//button[@data-qa=\"signup-button\"]")).click();
    }
}