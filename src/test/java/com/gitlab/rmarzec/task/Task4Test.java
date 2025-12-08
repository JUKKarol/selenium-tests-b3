package com.gitlab.rmarzec.task;

import com.gitlab.rmarzec.model.YTTile;
import com.gitlab.rmarzec.page.YouTubePage;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

public class Task4Test extends BaseTest {
    private static final String YOUTUBE_URL = "https://www.youtube.com/";

    @Test
    public void Task4Test() {
        List<YTTile> ytTileList = new ArrayList<>();

        driver.get(YOUTUBE_URL);

        try {
            WebElement acceptButton = wait.until(ExpectedConditions.elementToBeClickable(
                    YouTubePage.ACCEPT_COOKIES_BUTTON
            ));
            acceptButton.click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    YouTubePage.COOKIE_DIALOG
            ));
            System.out.println("Cookies accepted");
        } catch (Exception e) {
            System.out.println("Cookie button not found: " + e.getMessage());
        }

        WebElement shortsTab = wait.until(ExpectedConditions.elementToBeClickable(
                YouTubePage.SHORTS_TAB
        ));
        shortsTab.click();
        wait.until(ExpectedConditions.presenceOfElementLocated(
                YouTubePage.REEL_VIDEO
        ));

        try {
            WebElement channelLink = wait.until(ExpectedConditions.presenceOfElementLocated(
                    YouTubePage.SHORTS_CHANNEL_NAME
            ));
            String channelName = channelLink.getText();
            System.out.println("Shorts channel name: " + channelName);
        } catch (Exception e) {
            System.out.println("Failed to get Shorts channel name");
        }

        driver.get(YOUTUBE_URL);

        WebElement searchBox = wait.until(ExpectedConditions.presenceOfElementLocated(
                YouTubePage.SEARCH_BOX
        ));
        searchBox.clear();
        searchBox.sendKeys("Live");
        searchBox.sendKeys(Keys.RETURN);
        wait.until(ExpectedConditions.presenceOfElementLocated(
                YouTubePage.VIDEO_RENDERER
        ));

        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                YouTubePage.VIDEO_RENDERER
        ));

        List<WebElement> videoRenderers = driver.findElements(
                YouTubePage.VIDEO_RENDERER
        );

        int collected = 0;
        for (WebElement video : videoRenderers) {
            if (collected >= 12) {
                break;
            }

            try {
                YTTile tile = new YTTile();

                WebElement titleElement = video.findElement(
                        YouTubePage.VIDEO_TITLE
                );
                tile.setTitle(titleElement.getText());

                WebElement channelElement = video.findElement(
                        YouTubePage.CHANNEL_NAME
                );
                tile.setChannel(channelElement.getText());

                try {
                    WebElement lengthElement = video.findElement(
                            YouTubePage.VIDEO_LENGTH
                    );

                    String length = lengthElement.getText();
                    tile.setLength(length);

                    if(length.isEmpty())
                    {
                        tile.setLength("live");
                    }
                } catch (Exception e) {
                    tile.setLength("live");
                }

                ytTileList.add(tile);
                collected++;
            } catch (Exception e) {
                System.out.println("Error retrieving video data: " + e.getMessage());
            }
        }

        System.out.println("\n=== No live movies ===");
        for (YTTile tile : ytTileList) {
            if (!"live".equalsIgnoreCase(tile.getLength())) {
                System.out.println("Title: " + tile.getTitle());
                System.out.println("Length: " + tile.getLength());
                System.out.println("---");
            }
        }
    }
}