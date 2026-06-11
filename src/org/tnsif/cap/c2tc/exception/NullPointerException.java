package org.tnsif.cap.c2tc.exception;

public class NullPointerException {

	public static void main(String[] args) {
		String str=null;
		try
		{
			System.out.println(str.length());
			
		}catch(Exception e)
		{
			System.out.println(e);
		}
		finally
		{
			System.out.println("No matterwhat this block will get executed");
		}
	}

}
