package ObjectModule;

import org.testng.annotations.Test;

import crm.pom.Pim;

public class PimPage extends HrmBase {
	@Test
	public void pimModule() {
		precondition();
		login();
		Pim p=new Pim(driver);
		p.getPim().click();
	}

}

