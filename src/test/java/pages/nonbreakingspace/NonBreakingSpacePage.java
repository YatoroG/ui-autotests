package pages.nonbreakingspace;

import java.util.Map;
import org.openqa.selenium.By;
import pages.BasePage;
import pages.Page;

public class NonBreakingSpacePage extends BasePage implements Page {
    private final Map<String, By> buttons = Map.of(
            "Button", By.xpath(
                    "//button[translate(text(), '\u00A0', ' ')='My Button']")
    );

    @Override
    public void clickButton(String buttonName) {
        By locator = buttons.get(buttonName);
        click(locator);
    }

    @Override
    public void fillField(String fieldName, String value) {}

    @Override
    public void checkText(String fieldName, String value) {}

    @Override
    public void checkTextByAttributeValue(String fieldName, String value) {}

    @Override
    public void selectDropdown(String fieldName, String value) {}
}
