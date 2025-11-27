//package utilities;
//
//import org.testng.annotations.DataProvider;
//
//public class DataProviders {
//	
//	@DataProvider(name = "LoginData")
//	public Object[][] getData() throws Exception {
//
//	    String path = "C:\\Users\\Niroja\\eclipse-workspace\\Java\\Javaprogramming\\OpencartTestNgFramework\\testData\\Opencart_LoginTestData.xlsx";
//
//	    ExcelUtil xl = new ExcelUtil(path);
//
//	    int totalrows = xl.getRowCount("Sheet1");  // ⭐ skip header row
//	    int totalcols = xl.getCellCount("Sheet1", 1);
//
//	    String[][] logindata = new String[totalrows][totalcols];
//
//	    for (int i = 1; i <= totalrows; i++) {  // ⭐ start from row 1
//	        for (int j = 0; j < totalcols; j++) {
//	            logindata[i - 1][j] = xl.getCellData("Sheet1", i, j);
//	        }
//	    }
//
//	    return logindata;
//	}}
package utilities;

import org.testng.annotations.DataProvider;

public class DataProviders {
    
    @DataProvider(name = "LoginData")
    public Object[][] getData() throws Exception {

        String path = "C:\\Users\\Niroja\\eclipse-workspace\\Java\\Javaprogramming\\OpencartTestNgFramework\\testData\\Opencart_LoginTestData.xlsx";

        ExcelUtil xl = new ExcelUtil(path);

        int lastRow = xl.getRowCount("Sheet1");     // ✔ last row index (0-based)
        int totalCols = xl.getCellCount("Sheet1", 0); // ✔ read header row for col count

        Object[][] loginData = new Object[lastRow][totalCols];

        for (int i = 1; i <= lastRow; i++) {  // ✔ start at row 1 (skip header)
            for (int j = 0; j < totalCols; j++) {
                loginData[i - 1][j] = xl.getCellData("Sheet1", i, j);
            }
        }

        return loginData;
    }
}
