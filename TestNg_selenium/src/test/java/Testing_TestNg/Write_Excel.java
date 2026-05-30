package Testing_TestNg;

import org.testng.annotations.Test;

import org.testng.annotations.DataProvider;

import java.io.FileOutputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;



public class Write_Excel {
	
	 @DataProvider(name = "loginData")

	    public Object[][] getData() {

	        return new Object[][] {

	                {"Admin", "admin123"},
	                {"invalid", "test123"},
	                {"DemoUser", "invalid"}

	        };
	 }

 @Test(dataProvider = "loginData")

public void writeExcel( String username,String password)throws Exception {

	            
	    XSSFWorkbook workbook =new XSSFWorkbook();

	            
	     XSSFSheet sheet = workbook.createSheet("LoginData");

	            
	     sheet.createRow(0).createCell(0).setCellValue("Username");

         sheet.getRow(0).createCell(1).setCellValue("Password");

         Object[][] data = getData();

         for(int i = 0; i < data.length; i++)
         {
             sheet.createRow(i + 1).createCell(0).setCellValue(data[i][0].toString());

             sheet.getRow(i + 1).createCell(1).setCellValue(data[i][1].toString());
         }

	          
	      FileOutputStream file =new FileOutputStream("C:\\Users\\PC\\OneDrive\\Documents\\AllLoginData.xlsx");
	            
	       workbook.write(file);

	       workbook.close();

	       file.close();

	       System.out.println("Excel File Created");
	    
       }
 }

