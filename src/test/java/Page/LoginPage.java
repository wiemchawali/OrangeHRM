package Page;

import org.junit.Assert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Helper.Config;

public class LoginPage {

	@FindBy(xpath = "/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[1]/div/div[2]/input")
	WebElement username;

	@FindBy(xpath = "/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/form/div[2]/div/div[2]/input")
	WebElement pwd;

	@FindBy(xpath = "/html/body/div/div[1]/div[1]/header/div[1]/div[1]/span/h6")
	WebElement verifok;
	
	
	@FindBy(xpath ="/html/body/div/div[1]/div/div[1]/div/div[2]/div[2]/div/div[1]/div[1]/p")
	WebElement invalidMsg;

	public LoginPage() {
		PageFactory.initElements(Config.driver, this);

	}

	public void connect(String name, String mdp) {
		Config.attente(1000);
		username.sendKeys(name);
		pwd.sendKeys(mdp + Keys.ENTER);

	}

	public void verifvalid(String verif) {
		Assert.assertEquals(verif, verifok.getText());

	}
	
	public void verifInvalid(String invalid) {
		Assert.assertEquals(invalid, invalidMsg.getText());
		
		
		
		
	}
}
