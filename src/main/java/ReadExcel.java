
public class ReadExcel {
	public void readExcel() throws EncryptedDocumentException,IOException{
		FileInputStream fls=new FileInputStream("c:\\SeleniumFile\\dwsLogin.xlsx");
		WorkBook wb=WorkBookFactory.create(fls);
		Sheet sh=wb.getSheet("sheet1");
	}

}
