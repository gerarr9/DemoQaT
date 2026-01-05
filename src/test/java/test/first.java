package test;

import extensions.SelenideExtensions;
import org.example.ui.page.FormFieldPage;
import org.example.ui.page.MainPage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(SelenideExtensions.class)
public class first {


    @Test
    public void FormFieldTest() throws InterruptedException {
        MainPage.of().openFormFieldsPage();
        FormFieldPage formFieldPage = FormFieldPage.of();

        formFieldPage.inputName("Ruslan");
        formFieldPage.inputPassword("123321");
        Thread.sleep(5000);
    }
}
