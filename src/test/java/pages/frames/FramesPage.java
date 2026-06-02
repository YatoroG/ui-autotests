package pages.frames;

import java.util.Map;
import com.codeborne.selenide.Selenide;
import org.openqa.selenium.By;
import pages.BasePage;
import pages.Page;


import static com.codeborne.selenide.Selenide.$;

public class FramesPage extends BasePage implements Page {
    private final Map<String, By> frames = Map.of(
            "Outer", By.name("frame-outer"),
            "Inner", By.name("frame-inner")
    );

    private final Map<String, By> buttons = Map.of(
            "Edit", By.cssSelector("[data-action='edit']"),
            "Submit", By.xpath("//button[text()='Submit']"),
            "ClickMe", By.name("my-button"),
            "Primary", By.xpath("//button[contains(@class, 'btn-class')]")
    );

    private final Map<String, By> labels = Map.of(
            "Pressed", By.id("result")
    );

    private void switchToFrame(String frameName) {
        if ("Outer".equalsIgnoreCase(frameName)) {
            Selenide.switchTo().frame($(frames.get("Outer")));
        } else if ("Inner".equalsIgnoreCase(frameName)) {
            Selenide.switchTo().frame($(frames.get("Outer")));
            Selenide.switchTo().frame($(frames.get("Inner")));
        }
    }

    @Override
    public void clickButton(String buttonName) {
        String[] parts = buttonName.split("\\.");
        String frameName = parts[0];
        String realButtonName = parts[1];

        switchToFrame(frameName);
        click(buttons.get(realButtonName));
        Selenide.switchTo().defaultContent();
    }

    @Override
    public void checkText(String fieldName, String value) {
        String[] parts = fieldName.split("\\.");
        String frameName = parts[0];
        String realLabelName = parts[1];

        switchToFrame(frameName);
        shouldHaveText(labels.get(realLabelName), value);
        Selenide.switchTo().defaultContent();
    }

    @Override
    public void fillField(String fieldName, String value) {}

    @Override
    public void checkTextByAttributeValue(String fieldName, String value) {}

    @Override
    public void selectDropdown(String fieldName, String value) {}
}
