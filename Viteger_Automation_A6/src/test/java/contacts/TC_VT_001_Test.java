package contacts;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.crm.viteger.genericutility.BaseClass;
import com.crm.viteger.genericutility.ListenerUtility;
import com.crm.viteger.objectrepository.HomePage;

@Listeners(ListenerUtility.class)
public class TC_VT_001_Test  extends BaseClass
{
	@Test
	public void clickOnContacts()
	{
		HomePage hp= new HomePage(driver);
		hp.getContactsLink().click();
		Assert.assertTrue(driver.getTitle().contains("Contacts "));
		test.log(Status.PASS, "Contacts page is displayed");
	}

}
