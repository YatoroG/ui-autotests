package pages;

import java.util.Map;
import java.util.function.Supplier;
import pages.classattr.ClassAttributePage;
import pages.frames.FramesPage;
import pages.nonbreakingspace.NonBreakingSpacePage;
import pages.sampleapp.SampleAppPage;
import pages.textinput.TextInputPage;


import static com.codeborne.selenide.Selenide.open;

public class PageRegistry {
    private static final Map<String, String> routes = Map.of(
            "SampleAppPage", "http://www.uitestingplayground.com/sampleapp",
            "FramesPage", "http://www.uitestingplayground.com/frames",
            "ClassAttributePage", "http://www.uitestingplayground.com/classattr",
            "TextInputPage", "http://www.uitestingplayground.com/textinput",
            "NonBreakingSpacePage", "http://www.uitestingplayground.com/nbsp"
    );

    private static final Map<String, Supplier<Page>> pages = Map.of(
            "SampleAppPage", SampleAppPage::new,
            "FramesPage", FramesPage::new,
            "ClassAttributePage", ClassAttributePage::new,
            "TextInputPage", TextInputPage::new,
            "NonBreakingSpacePage", NonBreakingSpacePage::new
    );

    public static Page load(String pageName) {
        System.out.println("Открываем страницу: " + routes.get(pageName));
        open(routes.get(pageName));
        return pages.get(pageName).get();
    }
}
