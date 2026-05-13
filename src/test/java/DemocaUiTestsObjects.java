import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import pages.RegistrationPage;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;


public class DemocaUiTestsObjects {

    RegistrationPage registrationPage = new RegistrationPage();


    @BeforeAll
    static void beforeAll(){
        Configuration.browserSize = "1920x1280";
        Configuration.baseUrl = "https://demoqa.com";
        Configuration.pageLoadStrategy = "eager";
        Configuration.holdBrowserOpen = true;
        Configuration.timeout = 2000;
    }

    @Test
    void fillingFormFieldsCSS() {
        open("/automation-practice-form");
        registrationPage.setFirstName("Serg");
        registrationPage.setLastName("Rzh");
        $("#lastName").setValue("Rzh");
        $("#userEmail").setValue("jc@mail.ru");
        $$("#genterWrapper label").filterBy(text("Male")).first().click();
        $("#userNumber").setValue("12345678901");

        // Дата рождения
        $("#dateOfBirthInput").click();
        $("select.react-datepicker__month-select").selectOption("January");
        $("select.react-datepicker__year-select").selectOption("1984");
        //$("div.react-datepicker__day:not(.react-datepicker__day--outside-month)").click();
        $("div.react-datepicker__day--012").click();

        // Предметы
        $("#subjectsInput").setValue("Bio").pressEnter();

        //Хобби
        $("label[for='hobbies-checkbox-2']").click();
        $$("#hobbiesWrapper label").filterBy(text("Sports")).first().click();

        //Адрес
        $("textarea#currentAddress").setValue("Адрес");

        //Картинка
        $("#uploadPicture").uploadFromClasspath("img.png"); //добавлена папка test/resources вложен файл img.png
        //$("input#uploadPicture").sendKeys("C:\\Users\\mesoi\\IdeaProjects\\qa_guru_37_2\\img.png");

        //штат и город
        $("#state").scrollTo().shouldBe(interactable).click();
        $$("div[class*='-option']").findBy(text("NCR")).click();
        $("#city").scrollTo().shouldBe(interactable).click();
        $$("div[class*='-option']").findBy(text("Delhi")).click();

        //нажимаем кнопку
        $("button#submit").click();

        //реконсиляция

        $(".modal-content").shouldBe(visible);

        //  Проверка по таблице
        $(".table-responsive")
                .$(byText("Student Name")).parent().shouldHave(text("Serg Rzh"));
        $(".table-responsive")
                .$(byText("Student Email")).parent().shouldHave(text("jc@mail.ru"));
        $(".table-responsive")
                .$(byText("Gender")).parent().shouldHave(text("Male"));
        $(".table-responsive")
                .$(byText("Mobile")).parent().shouldHave(text("1234567890"));
        $(".table-responsive")
                .$(byText("Date of Birth")).parent().shouldHave(text("12 January,1984"));
        $(".table-responsive")
                .$(byText("Subjects")).parent().shouldHave(text("Biology"));
        $(".table-responsive")
                .$(byText("Hobbies")).parent().shouldHave(text("Reading, Sports"));
        $(".table-responsive")
                .$(byText("Picture")).parent().shouldHave(text("img.png"));
        $(".table-responsive")
                .$(byText("Address")).parent().shouldHave(text("Адрес"));
        $(".table-responsive")
                .$(byText("State and City")).parent().shouldHave(text("NCR Delhi"));

        // Закрытие модального окна
        $("#closeLargeModal").click();

    }


    /*
    @Test
    void fillingFormFieldsXpath() {
        open("/automation-practice-form");
        $x("//input[@id='firstName']").setValue("Serg");
        $x("//input[@id='lastName']").setValue("Rzh");
        $x("//input[@id='userEmail']").setValue("jc@mail.ru");
        $x("//label[@for='gender-radio-1']").click();
       // $x("//div[@id='genterWrapper'] and [@value='male']").click();
        $x("//input[@id='userNumber']").setValue("12345678901");
        $x("//input[@id='dateOfBirthInput']").click();
        $x("//select[@class='react-datepicker__month-select']").selectOption("January");
        $x("//select[@class='react-datepicker__year-select']").selectOption("1984");
        $x("//div[contains(@class, 'react-datepicker__day') and text()='8' and not(contains(@class, 'outside-month'))]").click();
        $x("//input[@id='subjectsInput']").setValue("C").pressEnter();
        $x("//label[@for='hobbies-checkbox-2']").click();
        $x("//textarea[@id='currentAddress']").setValue("Адрес");
        $x("//input[@id='uploadPicture']").sendKeys("C:\\Users\\mesoi\\IdeaProjects\\qa_guru_37_2\\img.png");

        $x("//div[@id='state']").click();
        $x("//div[contains(@id,'react-select-3-option')][text()='NCR']").click();

        $x("//div[@id='city']").click();
        $x("//div[contains(@id,'react-select-4-option')][text()='Delhi']").click();
        $x("//button[@id='submit']").click();

        Assertions.assertTrue(3>2);

    }
*/

/*
    @Test
    void firsTest() {
        Assertions.assertTrue(3>2);
        System.out.println("###    firsTest()");
    } //Test

*/

}
