package StepDef;

import Helper.Config;
import Page.HomePage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePageStepDef {

	HomePage page;
	
	@When("utilisateur clique sur le {string}")
	public void utilisateur_clique_sur_le(String menuTitle) {
	
	page.clickOnMenu(menuTitle);	
	}
	@Then("la page de menu est affiché {string}")
	public void la_page_de_menu_est_affiché(String menuTitle) {
		page.verifmenu(menuTitle);
		Config.driver.quit();
	}

}
