package core.pageobjectmodel.examples;

import core.extensions.FindByExtended;
import core.pageobjectmodel.PageBase;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class LoginPage extends PageBase {

    @FindByExtended(dataTestId = "username")
    private List<WebElement> usernameInput;

    @FindByExtended(dataTestId = "password")
    private List<WebElement> passwordInput;

    @FindByExtended(dataTestId = "login-button")
    private List<WebElement> loginButton;

    @FindByExtended(dataTestId = "error")
    private List<WebElement> errorMessage;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterUsername(String username) {
        checkElementExists(usernameInput);
        sendKeysElement(usernameInput.get(0), username);
    }

    public void enterPassword(String password) {
        checkElementExists(passwordInput);
        sendKeysElement(passwordInput.get(0), password);
    }

    public void clickLoginButton() {
        checkElementExists(loginButton);
        clickElement(loginButton.get(0));
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    public boolean isErrorMessageDisplayed() {
        return !errorMessage.isEmpty();
    }

    public String getErrorMessageText() {
        checkElementExists(errorMessage);
        return errorMessage.get(0).getText();
    }
}
