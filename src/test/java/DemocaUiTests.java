import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Selenide.$;

public class DemocaUiTests {

    @BeforeAll
    static void beforeAll(){
        Configuration.browserSize = "1920x1080";
        Configuration.baseUrl = "https://demoqa.com";
        Configuration.pageLoadStrategy = "eager";
        //Configuration.holdBrowserOpen = true;
        Configuration.timeout = 5000;
    }

    String firstName;
    String lastName;
    String userEmail;
    String userNumber;
    String currentAddress;
    String genterWrapper;
    String monthSelect;
    String yearSelect;
    String daySelect;
    String paddedDay;
    String subjectsInput;
    String hobbiesWrapperSports;
    String hobbiesWrapperReading;
    String uploadPicture;
    String state;
    String city;

    @BeforeEach
    public void setup(){
        firstName = "Sergey";
        lastName = "Rzh";
        userEmail = "Sergey@sergey.ru";
        userNumber = "1234567890";
        currentAddress = "Adress 1";
        genterWrapper = "Male";
        monthSelect = "January";
        yearSelect = "1984";
        daySelect = "5";
        paddedDay = String.format("%03d", Integer.parseInt(daySelect));
        subjectsInput = "Biology";
        hobbiesWrapperSports = "Sports";
        hobbiesWrapperReading = "Reading";
        uploadPicture = "img.png";
        state = "NCR";
        city = "Delhi";
    }



    @Test
    void fillingFormFieldsCSS() {
        open("/automation-practice-form");
        $("#firstName").setValue(firstName);
        $("#lastName").setValue(lastName);
        $("#userEmail").setValue(userEmail);
        $$("#genterWrapper label").filterBy(text(genterWrapper)).first().click();
        $("#userNumber").setValue(userNumber);

        // Дата рождения
        $("#dateOfBirthInput").click();
        $("select.react-datepicker__month-select").selectOption(monthSelect);
        $("select.react-datepicker__year-select").selectOption(yearSelect);
        //$("div.react-datepicker__day:not(.react-datepicker__day--outside-month)").click();
        $("div.react-datepicker__day--" + paddedDay).click();

        // Предметы
        $("#subjectsInput").setValue(subjectsInput).pressEnter();

        //Хобби
        //$("label[for='hobbies-checkbox-2']").click();
        $$("#hobbiesWrapper label").filterBy(text(hobbiesWrapperReading)).first().click();
        $$("#hobbiesWrapper label").filterBy(text(hobbiesWrapperSports)).first().click();

        //Адрес
        $("textarea#currentAddress").setValue(currentAddress);

        //Картинка
        $("#uploadPicture").uploadFromClasspath(uploadPicture); //добавлена папка test/resources вложен файл img.png
        //$("input#uploadPicture").sendKeys("C:\\Users\\mesoi\\IdeaProjects\\qa_guru_41_2\\img.png");

        //штат и город
        $("#state").scrollTo().shouldBe(interactable).click();
        $$("div[class*='-option']").findBy(text(state)).click();
        $("#city").scrollTo().shouldBe(interactable).click();
        $$("div[class*='-option']").findBy(text(city)).click();

        //нажимаем кнопку
        $("button#submit").click();

        //реконсиляция

        $(".modal-content").shouldBe(visible);

        //  Проверка по таблице
        $(".table-responsive")
                .$(byText("Student Name")).parent().shouldHave(text(firstName+ " " +lastName));
        $(".table-responsive")
                .$(byText("Student Email")).parent().shouldHave(text(userEmail));
        $(".table-responsive")
                .$(byText("Gender")).parent().shouldHave(text(genterWrapper));
        $(".table-responsive")
                .$(byText("Mobile")).parent().shouldHave(text(userNumber));
        $(".table-responsive")
                .$(byText("Date of Birth")).parent().shouldHave(text(daySelect+ " " + monthSelect + "," + yearSelect));
        $(".table-responsive")
                .$(byText("Subjects")).parent().shouldHave(text(subjectsInput));
        $(".table-responsive")
                .$(byText("Hobbies")).parent().shouldHave(text(hobbiesWrapperReading + ", " + hobbiesWrapperSports));
        $(".table-responsive")
                .$(byText("Picture")).parent().shouldHave(text(uploadPicture));
        $(".table-responsive")
                .$(byText("Address")).parent().shouldHave(text(currentAddress));
        $(".table-responsive")
                .$(byText("State and City")).parent().shouldHave(text(state+ " " + city));

        // Закрытие модального окна
        $("#closeLargeModal").click();

        sleep(5000);
    }
}
