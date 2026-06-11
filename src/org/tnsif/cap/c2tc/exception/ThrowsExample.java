package org.tnsif.cap.c2tc.exception;

import java.io.IOException;

public class ThrowsExample {

	//amit
	void math() //noexception
	{
		System.out.println("No Exception");
	}
	//tilak
	void input() throws IOException
	{
		System.out.println("Device error");
	}
	//niveditha
	void division()throws ArithmeticException, IOException,ClassNotFoundException 
	{
		System.out.println("File not Found");
	}

	public static void main(String[] args) {
		ThrowsExample obj=new ThrowsExample();
		obj.math();
		
		try
		{
			obj.input();
		}catch(IOException e)
		{
			System.out.println(e);
		}
		try
		{
			obj.division();
		}catch(ArithmeticException e)
		{
			System.out.println(e);
		}catch(IOException e)
		{
			System.out.println(e);
		}catch(ClassNotFoundException e)
		{
			System.out.println(e);
		}
		
	}

}
