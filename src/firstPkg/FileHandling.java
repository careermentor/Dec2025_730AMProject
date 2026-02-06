package firstPkg;


import java.io.FileReader;
import java.util.Properties;


public class FileHandling 
{
	
	public static void readpropfile() throws Exception
	{
		FileReader fr = new FileReader("./Data/testdata.properties");
		
		Properties prop = new Properties();
		prop.load(fr);
		System.out.println(prop.get("username"));
		System.out.println(prop.get("url"));
		
	}

	public static void readtextfile() throws Exception
	{
		
		//File f = new File("C:\\TestData\\data.txt");  //file connection
	
		//File f = new File("./Data/abc.txt");
		//FileReader fr = new FileReader(f);
		
		FileReader fr = new FileReader("./Data/abc.txt");
		
		int r = fr.read();
		
		while(r!=-1)  //true
		{
			System.out.print((char)r);
			r = fr.read();
		}
		
		
		
	
	}
	
	public static void main(String[] args) throws Exception
	{
		readpropfile();
	}
	
}
