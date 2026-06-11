package org.tnsif.cap.c2tc.finaldemo;

class UPIApp
{
	final int Max_Daily_limit=100000;
	
	void showLimit()
	{
		System.out.println("daily transfer limit "+Max_Daily_limit);
	}
}

public class FinalVariable {

	public static void main(String[] args) {
		UPIApp obj=new UPIApp();
		obj.showLimit();
		obj.Max_Daily_limit=7623487;//error can't assign a new value to the final var

	}

}
