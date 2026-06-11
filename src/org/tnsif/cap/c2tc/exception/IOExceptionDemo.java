package org.tnsif.cap.c2tc.exception;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class IOExceptionDemo {

	public static void main(String[] args) throws IOException {
		try {
		BufferedReader br=new BufferedReader(new FileReader ("C:\\Users\\Admin\\OneDrive\\Desktop\\Java training Notes\\demo5i\\.txt"));
		String data=" ";
		while((data=br.readLine())!=null)
		{
			System.out.println(data);
		}

	}catch(Exception e)
	{
		System.out.println(e);
	}

}
}
