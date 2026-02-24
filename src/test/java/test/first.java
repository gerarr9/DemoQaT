package test;

import extensions.SelenideExtensions;
import org.example.strings.FormFieldPageLocators;
import org.example.ui.page.MainPage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(SelenideExtensions.class)
public class first {


    @Test
    public void FormFieldTest() throws InterruptedException {
        MainPage.of()
                .openFormFieldsPage()
                .inputNameField("Pop")
                .inputPasswordField("12333")
                .inputDrink(FormFieldPageLocators.MILK,FormFieldPageLocators.COFFEE)
                .inputColor(FormFieldPageLocators.BLUE)
                .inputLikeAuto(FormFieldPageLocators.YES)
                .inputEmail("gerarr999@yandex.ru")
                .inputMessage("Nu da da da ya da")
                .clickButton();
        Thread.sleep(3000);
    }
}
