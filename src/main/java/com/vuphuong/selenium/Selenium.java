/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.vuphuong.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 *
 * @author Admin
 */
public class Selenium {

    public static void main(String[] args) throws InterruptedException {
        seachGoogle();
    }
    
    public static void seachGoogle() throws InterruptedException{
        
        WebDriver myWeb = new ChromeDriver();
        
        myWeb.get("https://www.google.com");
        WebElement searchBox = myWeb.findElement(By.name("q"));
        searchBox.sendKeys("selenium java");
        searchBox.submit();
        
        Thread.sleep(5000);
        myWeb.quit();
        
    }
}
