package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Page.LoginPage;
import io.cucumber.java.en.Given;

public class CommunStepDef {

	
	@Given("utilisateur est connecté avec valide credentials")
	public void utilisateur_est_connecté_avec_valide_credentials() {
	Config.driver=new ChromeDriver ();
	Config.maximizewindow();
	String url= "https://opensource-demo.orangehrmlive.com/web/index.php/dashboard/index";
	Config.driver.get(url);
	
	LoginPage page= new LoginPage();
	page.connect("Admin", "admin123");
		
	    
	}
}
