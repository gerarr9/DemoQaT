package org.example.ui.page;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class FormFieldPage {

    private final SelenideElement form = $("#feedbackForm ");
    private final SelenideElement nameField = $("#name-input");
    private final SelenideElement passwordField = form.$("input[type='password']");

    public static FormFieldPage of() {
        return new FormFieldPage();
    }


    public FormFieldPage inputNameField(String text) {
        nameField.sendKeys(text);
        return this;
    }

    public FormFieldPage inputPasswordField(String text) {
        passwordField.sendKeys(text);
        return this;
    }
}
