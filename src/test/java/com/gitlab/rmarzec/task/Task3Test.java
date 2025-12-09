package com.gitlab.rmarzec.task;

import com.gitlab.rmarzec.page.GooglePage;
import com.gitlab.rmarzec.page.W3SchoolsPage;
import com.gitlab.rmarzec.page.YouTubePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

public class Task3Test extends BaseTest {
    private static final String GOOGLE_URL = "https://www.google.com/";
    private static final String W3SCHOOLS_URL = "https://www.w3schools.com/tags/tag_select.asp";
    private static final String SEARCH_QUERY = "HTML select tag - W3Schools";

    @Test
    public void Task3Test() {
        driver.get(GOOGLE_URL);

        WebElement acceptCookies = wait.until(ExpectedConditions.elementToBeClickable(GooglePage.ACCEPT_COOKIES));
        acceptCookies.click();

        WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(GooglePage.SEARCH_INPUT));
        searchInput.sendKeys(SEARCH_QUERY);

        WebElement luckyButton = wait.until(ExpectedConditions.elementToBeClickable(GooglePage.LUCKY_BUTTON));
        luckyButton.click();

        wait.until(ExpectedConditions.urlContains(W3SCHOOLS_URL));
        String currentUrl = driver.getCurrentUrl();

        if (!W3SCHOOLS_URL.equals(currentUrl)) {
            System.out.println("Current URL: " + currentUrl);
            driver.get(W3SCHOOLS_URL);
        }

        try {
            WebElement acceptButton = wait.until(ExpectedConditions.elementToBeClickable(
                    W3SchoolsPage.ACCEPT_COOKIES
            ));
            acceptButton.click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    YouTubePage.COOKIE_DIALOG
            ));
            System.out.println("Cookies accepted");
        } catch (Exception e) {
            System.out.println("Cookie button not found: " + e.getMessage());
        }
    }
}