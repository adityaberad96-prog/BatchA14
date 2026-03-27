package basics;

import java.io.FileInputStream;

public class Dataprovider {
	private Object WorkBookFactory;

	@Test
	public void readExcel() throws InterruptedException,IOException
	{
		FileInputStream fls=new FileInputStream("D:\\Selenium\\Book1.xlsx");
		WorkBook wb=((Object) WorkBookFactory).create(fls);
		Sheet sh=wb.getSheet()
	}

}
