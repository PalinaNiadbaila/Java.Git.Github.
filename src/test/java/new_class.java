import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static java.lang.Thread.sleep;

public class new_class {

    @Test
    void addSpendingTest() throws InterruptedException {
        open("https://auth.niffler.qa.guru/");
        $("#username").setValue("new_user");
        $("#password").setValue("123456");
        $("#login-button").click();
        sleep(2000);
        $("header").$(byText("New spending")).click();
        $("#amount").setValue("1001");
        $("#category").setValue("Education");
        $("#save").click();
        sleep(2000);
        $("[placeholder='Search']").setValue("Education").pressEnter();
        sleep(2000);
        $("tbody").$("tr").shouldHave(text("Education")).shouldHave(text("1001"));
        sleep(2000);
    }
}
