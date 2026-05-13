import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;

public class TestBoxTests {



    @BeforeAll
    static void beforeAll(){
        Configuration.browserSize = "1920x1080";
        Configuration.baseUrl = "https://demoqa.com";
        Configuration.pageLoadStrategy = "eager";
        //Configuration.holdBrowserOpen = true;
        Configuration.timeout = 5000;
    }

    String userName;
    String userEmail;
    String currentAddress;
    String permanentAddress;


    @BeforeEach
    public void setup(){
        userName = "Sergey";
        userEmail = "Sergey@sergey.ru";
        currentAddress = "Adress 1";
        permanentAddress = "Adress 2";
    }

    @Test
    void fillFormTest() {
        open("/text-box");
        $("#userName").setValue(userName);
        $("[id=userEmail]").setValue(userEmail);
        $("[id=currentAddress]").setValue(currentAddress);
        $("[id=permanentAddress]").setValue(permanentAddress);
        $("[id=submit]").click();
        $("#output #name").shouldHave(text("Sergey"));
        $("[id=output]").$("[id=email]").shouldHave(text(userEmail));
        $("[id=output]").$("[id=currentAddress]").shouldHave(text(currentAddress));
        $("[id=output]").$("[id=permanentAddress]").shouldHave(text(permanentAddress));

        sleep(5000);
    }


    // Негативные тесты
    @Test
    void invalidEmailTest() {
        open("/text-box");
        $("#userEmail").setValue("not-an-email");
        $("#submit").click();

        // Проверяем, что поле email подсветилось красным (появился CSS-класс ошибки)
        $("#userEmail").shouldHave(cssClass("field-error"));
        // Проверяем, что блок с результатом не отобразился
        $("#output").shouldNot(be(visible));

        sleep(5000);
    }

    @Test
    void emptyFormSubmitTest() {
        open("/text-box");
        $("#submit").click();

        // Проверяем, что блок с выводом данных отсутствует в DOM или не виден
        $("#output").shouldNot(be(visible));
        // Дополнительно: проверяем, что значения не заполнились (если id=name все же есть в DOM)
        $("#output #name").shouldNot(exist);

        sleep(5000);
    }

    @Test
    void incompleteEmailTest() {
        open("/text-box");
        $("#userName").setValue(userName);
        $("#userEmail").setValue("sergey@missingdomain"); // Без .ru/.com и т.д.
        $("#submit").click();

        // Проверяем наличие класса ошибки у поля
        $("#userEmail").shouldHave(cssClass("field-error"));
        // Проверяем, что имя "Sergey" не появилось в итоговом блоке, так как форма не отправилась
        $("#output").shouldNot(be(visible));

        sleep(5000);
    }

}
