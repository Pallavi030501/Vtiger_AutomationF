package organizations;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.crm.viteger.genericutility.BaseClass;
import com.crm.viteger.genericutility.ListenerUtility;
import com.crm.viteger.objectrepository.HomePage;
import com.crm.viteger.objectrepository.OrganizationPage;

@Listeners(ListenerUtility.class)
public class TC_VT_012_Test extends BaseClass
{
  @Test
  public void createOrganization() throws EncryptedDocumentException, IOException
  {
	  HomePage hp=new HomePage(driver);
	  hp.getOrganizationLink().click();
	  
	  OrganizationPage op=new OrganizationPage(driver);
	  op.getCreateIconOrganization().click();
	  int number=jutil.getRandomNumber(); //can not create same name organization name so concat random number
	  op.getOrganizationNameTextField().sendKeys(eutil.getStringDataFromExcel("Organizations", 3, 0)+number);
	  op.getSaveButton().click();
	  Assert.assertTrue(op.getGetOrganizationHeaderText().getText().contains(eutil.getStringDataFromExcel("Organizations", 3, 0)));
	  test.log(Status.PASS, "Organization is created with mandatory fields");
  }
}
