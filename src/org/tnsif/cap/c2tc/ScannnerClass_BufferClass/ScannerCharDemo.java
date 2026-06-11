package org.tnsif.cap.c2tc.ScannnerClass_BufferClass;
import java.util.Scanner;
public class ScannerCharDemo {

	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		
		System.out.println("Enter a String ");
		char c=scan.next().charAt(2);
		System.out.println("The third character of the input string is "+c);
		scan.close();
		
	}

}
