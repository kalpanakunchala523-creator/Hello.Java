package com.properties;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java .util.Properties;


public class PropPractice {

	public static void main(String[] args) throws Exception{
		File file= new File("dbconfig.properties");
		if(!file.exists());
		file.createNewFile();
		Properties prop = new Properties();
		prop.setProperty("Url","localhost");
		prop.setProperty("Username","Kalpana");
		prop.setProperty("Password"," Kal123");
		
		FileOutputStream fos= new FileOutputStream(file);
		prop.store(fos ,"");
		// TODO Auto-generated method stub

	}

}
