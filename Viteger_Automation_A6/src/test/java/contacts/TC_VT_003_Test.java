package contacts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.crm.viteger.genericutility.BaseClass;
import com.crm.viteger.genericutility.ListenerUtility;
import com.crm.viteger.objectrepository.ContactsPage;
import com.crm.viteger.objectrepository.HomePage;

@Listeners(ListenerUtility.class)
public class TC_VT_003_Test extends BaseClass
{
  @Test
  public void createContactWithOrganization() throws EncryptedDocumentException, IOException
  {
	  HomePage hp=new HomePage(driver);
	  hp.getContactsLink().click();
	  
	  ContactsPage cp= new ContactsPage(driver);
	  cp.getCreateIcon().click();
	  cp.getLastnameTextField().sendKeys(eutil.getStringDataFromExcel("Contacts", 2, 0));
	  cp.getOrganizationSelection().click();
	  
	  wutil.switchToWindow(driver, "Accounts&action");
	  cp.getThirdOrganization().click();
	  
	  wutil.switchToWindow(driver, "Contacts&action");
	  cp.getSaveButton().click();
	  Assert.assertTrue(cp.getHeaderText().isDisplayed());
	  test.log(Status.PASS, "Contacts has been created with organization name");
	  
  }
}
