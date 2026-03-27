package ddt;   

import java.io.FileInputStream;
import java.io.IOException;

public class DataProvider {
	@Test
		
	
	
	public void EvenOdd() throws EncryptedDocumentException,IOException
	{
		FileInputStream fis=new FileInputStream("");
		WorkBook wb=WorkbookFactory.create(fis);
		org.apache.poi.ss.usermodel.Sheet sh=wb.getSheet("Sheet2");
		
		int row=sh.getPhysicalNumberOfRows();
		int col=sh.getRow(0).getPhysicalNumberofCells();
		
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				String str=sh.getRow(i).getcell(j).toString();
				double num=Double.valueOf(str);
				if(num%2==0)
					System.out.println(num+"is Even number.");
				else
					System.out.println(num+"is odd number.");
			}
		}
	}
	}



