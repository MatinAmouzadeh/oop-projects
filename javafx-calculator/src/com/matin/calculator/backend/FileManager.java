package com.matin.calculator.backend;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.math.BigInteger;
import java.util.Scanner;

public class FileManager 
{
	private File file;
	private int CRow;
	private String DataArray[];

	public FileManager ()
	{
		this.CRow=0;
		this.file=new File ("CalculatorFile.txt");
		try {
			this.file.createNewFile();
		} catch (IOException e) {
			//مشکل در فایل
		}
		this.DataArray=new String[1000];
	}

	public int Save(String Information)
	//0:ارور فضای ناکافی
	//1:همه چی ردیفه
	//-3= مشکل  در انجام عملیات
	{
		System.out.println("0");
		this.CRow=FileToArray(this.DataArray);
		if (CRow==1000)
			return 0;//ارور فضای ذخیره سازی بده

		else 
		{
			System.out.println("1");
			DataArray[CRow] = Information;
			CRow++; // اضافه کن این خطو
			System.out.println("3");
			ArrayToFile(DataArray);
			return 1;
		}

	}

	public String Load()
	{
	    this.CRow = FileToArray(this.DataArray);

	    // اگر فایل خالی است
	    if (CRow <= 0)
	        return "";

	    String Return ="";

	    for (int x=0; x<CRow; x++)
	    {
	        Return+=DataArray[x];
	        if (x<CRow-1)
	            Return+="#";
	    }

	    return Return;
	}


	private int FileToArray(String DataArray[])
	{
		int Row=0;
		try {
			Scanner FileScanner= new Scanner(this.file);
			while(FileScanner.hasNextLine())
			{
				DataArray[Row++]=FileScanner.nextLine();
			}
		}catch (Exception e) {
			return -1;
		}

		this.CRow = Row;

		return Row;
	}

	private void ArrayToFile(String DataArray[])
	{
		try (PrintWriter FM1 = new PrintWriter(this.file)) //فایل رو با وجود ارور نیز سیو میکنه
		{
			for(int x=0; x<this.CRow; x++)
			{
				FM1.write(DataArray[x]+"\n");
			}
			FM1.close();
		}
		catch (IOException e) {
			System.out.println("3");
		}
	}
}
