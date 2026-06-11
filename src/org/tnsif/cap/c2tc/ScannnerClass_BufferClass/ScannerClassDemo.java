package org.tnsif.cap.c2tc.ScannnerClass_BufferClass;
import java.util.Scanner;
//Import the Scanner class
//Create a scanner object
//prompt the user for input
//Read input using scanner method
//Validate
//Close the scanner


public class ScannerClassDemo {

	public static void main(String[] args) {
	   Scanner scan=new Scanner(System.in);
	   System.out.println("Enter your name");
	       String name = scan.nextLine();
	     System.out.println("Enter your age");
	       int age= scan.nextInt();
	       System.out.println(name);
	       System.out.println(age);
	       scan.close();
	}

}
