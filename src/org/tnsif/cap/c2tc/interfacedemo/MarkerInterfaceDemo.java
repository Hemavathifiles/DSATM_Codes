package org.tnsif.cap.c2tc.interfacedemo;

public class MarkerInterfaceDemo {

	public static void main(String[] args) {
		
		Registerable s=new Student(12,"Hima",2000.33,"java");
		Registerable s1=new Student(14,"Akash",2000.33,"java");
		Object obj=new Object();
		if(obj instanceof Registerable)
		{
			System.out.println("Student is registered for this course");
		}
		else
		{
			System.out.println("Student is not registered for this course");
		}

	}

}
