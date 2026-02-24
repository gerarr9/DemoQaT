package org.example.ui.page;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;
public class FormFieldPage {

    private final SelenideElement form = $("#feedbackForm ");
    private final SelenideElement nameField = $("#name-input");
    private final SelenideElement passwordField = form.$("input[type='password']");
    private final SelenideElement emailField = $("#email");
    private final SelenideElement massageField = $("#message");
    private final SelenideElement submitButton = $("#submit-btn");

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

    public FormFieldPage inputDrink(String... drink) {
        for (String s : drink) {
            $(s).click();
        }
        return this;
    }

    public FormFieldPage inputColor(String color) {
        $(color).click();
        return this;
    }

    public FormFieldPage inputLikeAuto(String input) {
        $(input).click();
        return this;
    }

    public FormFieldPage inputEmail(String emil){
        emailField.sendKeys(emil);
        return this;
    }

    public FormFieldPage inputMessage(String message){
        massageField.sendKeys(message);
        return this;
    }

    public FormFieldPage clickButton(){
        submitButton.click();
        return this;
    }
}
