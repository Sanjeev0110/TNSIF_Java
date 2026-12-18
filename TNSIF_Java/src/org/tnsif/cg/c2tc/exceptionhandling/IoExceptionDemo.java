package org.tnsif.cg.c2tc.exceptionhandling;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class IoExceptionDemo {

	public static void main(String[] args) {

		File file = new File("C:\\Users\\sanje\\OneDrive\\Desktop\\Java_core\\demo.txt");

		if (file.exists())
		{
			try (BufferedReader br = new BufferedReader(new FileReader(file)))
			{
				String data;
				while ((data = br.readLine()) != null)
				{
					System.out.println(data);
				}
			}
			catch (IOException e)
			{
				System.out.println("Problem while reading the file: " + e.getMessage());
			}
		}
		else
		{
			System.out.println("File not found: " + file.getAbsolutePath());
		}
	}

}