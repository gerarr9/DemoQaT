package test;

import extensions.SelenideExtensions;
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
                .inputPasswordField("12333");
        Thread.sleep(3000);
    }
}
