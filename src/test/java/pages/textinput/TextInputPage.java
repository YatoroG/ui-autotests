package pages.textinput;

import java.util.Map;
import org.openqa.selenium.By;
import pages.BasePage;
import pages.Page;

public class TextInputPage extends BasePage implements Page {
    private final Map<String, By> fields = Map.of(
            "ButtonName", By.id("newButtonName")
    );

    private final Map<String, By> buttons = Map.of(
            "Button", By.id("updatingButton")
    );

    private final Map<String, By> labels = Map.of(
            "ButtonLabel", By.id("updatingButton")
    );

    @Override
    public void fillField(String fieldName, String value) {
        By locator = fields.get(fieldName);
        fillField(locator, value);
    }

    @Override
    public void clickButton(String buttonName) {
        By locator = buttons.get(buttonName);
        click(locator);
    }

    @Override
    public void checkText(String fieldName, String value) {
        By locator = labels.get(fieldName);
        shouldHaveText(locator, value);
    }

    @Override
    public void checkTextByAttributeValue(String fieldName, String value) {}

    @Override
    public void selectDropdown(String fieldName, String value) {}
}
