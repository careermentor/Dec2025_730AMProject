package secondPkg;


import java.io.FileInputStream;


import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class FileHandling_Excel 
{
	
	public static void readexcelfile() throws Exception 
	{
		FileInputStream fis = new FileInputStream("./Data/ds1.xlsx");
		
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		
		XSSFSheet sh1 = wb.getSheet("data");
		
		int nr =  sh1.getPhysicalNumberOfRows();
		System.out.println(nr);  //5
		
		//this is for loop - row 
		for(int i=0; i<nr; i++)  //i=0, nr=5, 0<5, i=1, 1<5, i=4, 4<5, i=5, 5<5
		{
			XSSFRow row  = sh1.getRow(i);  //i=0, i=1, i=2, i=3, i=4
			
			int nc = row.getPhysicalNumberOfCells(); //i=0, nc=2, i=1, nc=3
			
			//this is for loop - cell/column
			for(int j=0; j<nc; j++) //i=0, nc=2, j=0, 0<2
			{
				XSSFCell col = row.getCell(j); //j=0
				
				if(col.getCellType() == CellType.STRING )
				{
					System.out.print(col.getStringCellValue() + "    ");
				}
				
				else if(col.getCellType() == CellType.NUMERIC )
				{
					System.out.print(col.getNumericCellValue() + "    ");
				}
				
				else if(col.getCellType() == CellType.BOOLEAN )
				{
					System.out.print(col.getBooleanCellValue() + "    ");
				}
			
				else 
				{
					System.out.print(col.getDateCellValue() + "    ");
				}
			
				
				
				
				
			}
			
			System.out.println();
		}
		
		/*
		//first row
		XSSFRow row1  = sh1.getRow(0);
		
		XSSFCell col1 = row1.getCell(0);
		System.out.print(col1.getStringCellValue() + "    ");
		
		XSSFCell col2 = row1.getCell(1);
		System.out.print(col2.getStringCellValue() + "    ");
		
		System.out.println();
		
		//second row
				XSSFRow row2  = sh1.getRow(1);
				
				XSSFCell col21 = row2.getCell(0);
				System.out.print(col21.getStringCellValue() + "    ");
				
				XSSFCell col22 = row2.getCell(1);
				System.out.print(col22.getStringCellValue() + "    ");
				
				XSSFCell col23 = row2.getCell(2);
				System.out.print(col23.getStringCellValue() + "    ");
				
				System.out.println();
	
	*/
	}
	
	public static void main(String[] args) throws Exception
	{
		readexcelfile();
	}
	
}
