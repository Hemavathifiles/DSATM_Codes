package org.tnsif.cap.c2tc.oops;

class Course
{
	String courseName="Java Programming";
	
	void showCourse()
	{
		System.out.println("Couse :"+courseName);
	}
}

class Student extends Course
{
	String studentName="Amit";
	
	void showStudent()
	{
		System.out.println("Student :"+studentName);
	}
}

public class SingleLevelInheritance {

	public static void main(String[] args) {
		Student student=new Student();
		student.showStudent();
		student.showCourse();

	}

}
