package organizations;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.crm.viteger.genericutility.BaseClass;
import com.crm.viteger.genericutility.ListenerUtility;
import com.crm.viteger.objectrepository.HomePage;

@Listeners(ListenerUtility.class)
public class TC_VT_011_Test extends BaseClass
{
	@Test
	public void clickOnOrganizations()
	{
		HomePage hp= new HomePage(driver);
		hp.getOrganizationLink().click();
		Assert.assertTrue(driver.getTitle().contains("Organizations "));
		test.log(Status.PASS, "Organizations page is displayed");
	}

}
