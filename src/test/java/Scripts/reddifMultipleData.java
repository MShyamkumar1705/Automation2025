package Scripts;

import org.testng.annotations.Test;

import base.baseTest;
import genericUtility.ExcelUtility;
import pageObjectModels.NinjaPOM;
import pageObjectModels.reddifDataProvider;

public class reddifMultipleData extends baseTest {
	public ExcelUtility eW;

    @Test(priority=1, dataProvider = "reddif", dataProviderClass = ExcelUtility.class)
    public void readMultipleData(String user, String pass) {

        reddifDataProvider rdp = new reddifDataProvider(driver);

        rdp.login(user, pass);

        System.out.println("Attempted login with: " + user);
        System.out.println("Error: " + rdp.fetchError());
    }
    
    
    @Test(priority = 0, dataProvider = "reddif", dataProviderClass = ExcelUtility.class)
    public void NinjaMultipleData(String user, String pass) {

        NinjaPOM rdp = new NinjaPOM(driver);

        rdp.ninjaLogin(user, pass);
    }
    
   
    
}
