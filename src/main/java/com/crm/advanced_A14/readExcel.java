package com.crm.advanced_A14;
import java.io.FileInputStream;
import org.w3c.dom.events.EventException;

public class readExcel {

	@Test
	public void readExcel() throws EventException,IOException{
		FileInputStream fls=new FileInputStream("c:\\SeleniumFile\\dwsLogin.xlsx");
		Object WorkBookFactory;
		WorkBook wb=WorkBookFactory.create(fis);
		Sheet sh=wb.getSheet("sheet1");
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
