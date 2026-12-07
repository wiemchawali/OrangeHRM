package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Page.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDef {

	@Given("admin is on login page")
	public void admin_is_on_login_page() {
		Config.driver = new ChromeDriver();
		Config.maximizewindow();
		String url = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
		Config.driver.get(url);
	}

	@When("admin enter correct username {string} et correct password {string}")
	public void admin_enter_correct_username_admin_et_correct_password(String username, String password) {
		LoginPage x = new LoginPage();
		x.connect(username, password);

	}

	@Then("admin directed to the homepage that contains {string}")
	public void admin_directed_to_the_homepage_that_contains(String verif) {
		LoginPage x = new LoginPage();
		x.verifvalid(verif);
		Config.driver.quit();
	}

	@When("admin enter incorrect username {string} et incorrect password {string}")

	public void admin_enter_incorrect_username_et_incorrect_password(String username, String password) {
		LoginPage x = new LoginPage();
		x.connect(username, password);
		

	}

	@Then("admin is still on login page that contains message {string}")
	public void admin_is_still_on_login_page_that_contains_message(String verif) {

		LoginPage x = new LoginPage();
		x.verifInvalid(verif);

	}

}