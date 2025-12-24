package Scripts;

import org.testng.annotations.Test;

import genericUtility.ExcelUtility;

public class ReadData {
	
	public ExcelUtility eW=new ExcelUtility(); ;
	 @Test(priority = 1)
	    public void readData() throws Throwable {
	    	String text = eW.readExcelFile("ninja");
	    	System.out.println(text);
	    	
	    }

}
