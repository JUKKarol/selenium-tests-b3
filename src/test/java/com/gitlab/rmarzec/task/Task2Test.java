package com.gitlab.rmarzec.task;

import com.gitlab.rmarzec.framework.utils.DriverFactory;
import com.gitlab.rmarzec.pages.WikipediaPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class Task2Test extends BaseTest {
    private static final String WIKIPEDIA_URL = "https://pl.wikipedia.org/wiki/Wiki";

    @Test
    public void Task2Test() {
        driver.get(WIKIPEDIA_URL);

        WebElement languageButton = wait.until(ExpectedConditions.elementToBeClickable(WikipediaPage.LANGUAGE_BUTTON));
        languageButton.click();

        List<WebElement> languageLinks = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(WikipediaPage.LANGUAGE_LINKS));

        System.out.println("Languages:");

        List<String> printedLanguages = new ArrayList<>();

        for (WebElement language : languageLinks) {
            String languageName = language.getText();

            if (!printedLanguages.contains(languageName)) {
                if ("English".equals(languageName)) {
                    System.out.println(languageName + ": " + language.getAttribute("href"));
                } else {
                    System.out.println(languageName);
                }
                printedLanguages.add(languageName);
            }
        }
    }
}