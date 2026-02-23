package org.example.ui.page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;

public class MainPage {
    private final SelenideElement formField = $x("//a[text()='Form Fields'] ");

    public static MainPage of() {
        return new MainPage();
    }

    public FormFieldPage openFormFieldsPage() {
        formField.click();
        return new FormFieldPage();
    }
}
