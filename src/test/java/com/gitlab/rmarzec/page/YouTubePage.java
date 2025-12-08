package com.gitlab.rmarzec.page;

import org.openqa.selenium.By;

public class YouTubePage {
    public static final By ACCEPT_COOKIES_BUTTON = By.cssSelector("button[aria-label*='Zaakceptuj'], button[aria-label*='Accept']");
    public static final By COOKIE_DIALOG = By.cssSelector("ytd-consent-bump-v2-lightbox, tp-yt-paper-dialog");
    public static final By SHORTS_TAB = By.cssSelector("a[title='Shorts'][tabindex='-1']");
    public static final By REEL_VIDEO = By.xpath("//ytd-reel-video-renderer | //ytd-shorts");
    public static final By SHORTS_CHANNEL_NAME = By.cssSelector("span.yt-core-attributed-string.ytReelChannelBarViewModelChannelName");
    public static final By SEARCH_BOX = By.cssSelector("form.ytSearchboxComponentSearchForm input");
    public static final By VIDEO_RENDERER = By.xpath("//ytd-video-renderer");
    public static final By VIDEO_TITLE = By.xpath(".//a[@id='video-title']");
    public static final By CHANNEL_NAME = By.xpath(".//div[@id='channel-info'] //yt-formatted-string[@id='text' and contains(@class,'style-scope') and contains(@class,'ytd-channel-name')]");
    public static final By VIDEO_LENGTH = By.xpath(".//div[@class='thumbnail-overlay-badge-shape style-scope ytd-thumbnail-overlay-time-status-renderer']");
}
