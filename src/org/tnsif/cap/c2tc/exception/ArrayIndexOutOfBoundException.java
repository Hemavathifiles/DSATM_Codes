package org.tnsif.cap.c2tc.exception;

public class ArrayIndexOutOfBoundException {

	public static void main(String[] args) {
		
		int arr[]=new int[4]; //start=0 and end =3 ,4 elements
		
		try
		{
			   int i=arr[5];
			   System.out.println(i);
		}catch(Exception e)
		{
			System.out.println(e);
		}

	}

}
