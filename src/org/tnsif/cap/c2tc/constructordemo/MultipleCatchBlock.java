package org.tnsif.cap.c2tc.constructordemo;

public class MultipleCatchBlock {

	public static void main(String[] args) {
		       int numbers[]=new int[4]; //0-3 
		       try
		       {
		    	   numbers[9]=50/0;  
		       }catch(ArithmeticException e)
		       {
		    	   System.out.println("Arithmetic Exception "+e.getMessage());
		       }
		       catch(ArrayIndexOutOfBoundsException e)
		       {
		    	   System.out.println("Array index Exception "+e.getMessage());
		       }
		      
	}

}
