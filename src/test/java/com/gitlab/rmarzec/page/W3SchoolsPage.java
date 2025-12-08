package com.gitlab.rmarzec.page;

import org.openqa.selenium.By;

public class W3SchoolsPage {
    public static final By ACCEPT_COOKIES = By.xpath("//span[@class='fast-cmp-home-accept'] /button[@class='fast-cmp-button-primary']");
    public static final By TRY_IT_BUTTON = By.cssSelector("(a.w3-btn.w3-margin-bottom");

    public static class TryItEditor {
        public static final By IFRAME_RESULT = By.id("iframeResult");
        public static final By HEADER_TEXT = By.xpath("//h1[contains(text(), 'The select element')]");
        public static final By SELECT_CARS = By.id("cars");
    }
}