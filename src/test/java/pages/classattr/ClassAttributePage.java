package pages.classattr;

import java.util.Map;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import pages.BasePage;
import pages.Page;


import static com.codeborne.selenide.Selenide.switchTo;

public class ClassAttributePage extends BasePage implements Page {
    private final Map<String, By> buttons = Map.of(
            "Yellow", By.xpath(
                    "//button[contains(concat(' ', normalize-space(@class), ' '), ' btn-warning ')]"),
            "Blue", By.xpath(
                    "//button[contains(concat(' ', normalize-space(@class), ' '), ' btn-primary ')]"),
            "Green", By.xpath(
                    "//button[contains(concat(' ', normalize-space(@class), ' '), ' btn-success ')]")
    );

    @Override
    public void clickButton(String buttonName) {
        By locator = buttons.get(buttonName);
        click(locator);
    }

    @Override
    public void checkText(String fieldName, String value) {
            Alert alert = switchTo().alert();
            String actualText = alert.getText();
            alert.accept();
            org.junit.jupiter.api.Assertions.assertEquals(value, actualText);
    }
    @Override
    public void fillField(String fieldName, String value) {}

    @Override
    public void checkTextByAttributeValue(String fieldName, String value) {}

    @Override
    public void selectDropdown(String fieldName, String value) {}
}
