package ObjectModule;

import org.testng.annotations.Test;

import crm.pom.Admin;

public class AdminPage extends HrmBase{
	@Test
	public void admin() {
		precondition();
		login();
		Admin ad=new Admin(driver);
		ad.getAdmin().click();
	}

}


