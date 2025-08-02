package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageClass {

	private WebDriver driver;

	public LoginPageClass(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "user-name") private WebElement UserName;
	@FindBy(id = "password") private WebElement Password;
	@FindBy(id = "login-button") private WebElement LoginButton;
	@FindBy(xpath="//button[text()='Open Menu']") private WebElement MenuButton;
	@FindBy(id="logout_sidebar_link") private WebElement LogOutButton;
	@FindBy(xpath=" //h3[@data-test='error']") private WebElement loginErrorMassage;

	public void enterUserName(String userName) {
		UserName.clear();
		UserName.sendKeys(userName);
	}

	public void enterPassword(String password) {
		Password.clear();
		Password.sendKeys(password);
	}

	public void clickOnLoginButton() {
		LoginButton.click();
	}
	
	public void clickOnMenuButton() {
		MenuButton.click();
	}
	
	public void clickOnLogOutButton() {
		LogOutButton.click();
	}
	
	public String LoginErrorMassage() {
		String ErrorMassage = loginErrorMassage.getText();
		return ErrorMassage;
	}
}
	


