package com.gitlab.rmarzec.pages;

import org.openqa.selenium.By;

public class WikipediaPage {
    public static final By LANGUAGE_BUTTON = By.id("p-lang-btn");
    public static final By LANGUAGE_LINKS = By.cssSelector("div.row.uls-language-list li a");
}