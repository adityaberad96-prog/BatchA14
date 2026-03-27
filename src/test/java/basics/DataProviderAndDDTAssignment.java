package  basics;

import   java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.testng.annotations.Test;

import   ddt.EncryptedDocumentException;

  public class DataProviderAndDDTAssignment<WorkBook> {
	
	     @Test
  public void EvenOdd(Object WorkbookFactory) throws EncryptedDocumentException,IOException
{
	    FileInputStream fis=new FileInputStream("");
	    WorkBook wb=((Object) WorkbookFactory).create(fis);
	    org.apache.poi.ss.usermodel.Sheet sh=( (Sheet) wb).getSheet("Sheet2");
	
	int row=sh.getPhysicalNumberOfRows();
	int col=sh.getRow(0).getPhysicalNumberOfCells();
	
	for(int i=0;i<row;i++) {
		for(int j=0;j<col;j++) {
			String str=sh.getRow(i).getCell(j).toString();
			double num=Double.valueOf(str);
			if(num%2==0)
				System.out.println(num+"is Even number.");
			else
				System.out.println(num+"is odd number.");
		}
	}
}
}
