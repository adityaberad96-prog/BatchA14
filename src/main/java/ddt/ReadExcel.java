package ddt;

import java.io.FileInputStream;       
import java.util.Set;

import org.w3c.dom.events.EventException;

public class ReadExcel<WorkBook> {
	
	public void readExcel() throws EventException,IOException{
		FileInputStream fls=new FileInputStream("c:\\SeleniumFile\\dwsLogin.xlsx");
		Object WorkBookFactory;
		WorkBook wb=WorkBookFactory.create(fis);
		Set sh=wb.getSheet("sheet1");
		String email1=sh.getRow(0).getCell(0).toString();
		System.out.println(email1);
		String pass1=sh.getRow(0).getCell(1).toString();
		System.out.println(pass1);
		
		
		String email1=sh.getRow(1.getCell(0).toString();
		System.out.println(email1);
		String pass1=sh.getRow(1).getCell(1).toString();
		System.out.println(pass1);
		
		String email1=sh.getRow(2).getCell(0).toString();
		System.out.println(email1);
		String pass1=sh.getRow(2).getCell(1).toString();
		System.out.println(pass1);
	}

}
ssdsd

}
