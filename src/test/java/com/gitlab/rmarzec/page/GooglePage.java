package com.gitlab.rmarzec.page;

import org.openqa.selenium.By;

public class GooglePage {
    //change to more generic
    public static final By ACCEPT_COOKIES = By.xpath("//button[contains(., 'Zaakceptuj wszystko')]");
    public static final By SEARCH_INPUT = By.cssSelector("textarea[title='Szukaj']");
    public static final By LUCKY_BUTTON = By.xpath("(//input[@value='Szczęśliwy traf' and @type='submit'])[1]");
}