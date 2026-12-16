package org.tnsif.cg.c2tc.userdefinedinput;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class BufferedReaderDemo {

	public static void main(String[] args) throws IOException
	{
		File file = new File("C:\\Users\\sanje\\OneDrive\\Desktop\\Java_core\\demo.txt");

		if (file.exists())
		{
			BufferedReader br = new BufferedReader(new FileReader(file));
			String data;
			while ((data = br.readLine()) != null)
			{
				System.out.println(data);
			}
			br.close();
		}
		else
		{
			System.out.println("File not found: " + file.getAbsolutePath());
		}
	}

}