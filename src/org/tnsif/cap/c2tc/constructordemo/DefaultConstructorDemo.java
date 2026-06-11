package org.tnsif.cap.c2tc.constructordemo;


class User1
{
	String name;
	int age;
	
//	 User1()
//	 {
//		 name="Guest";
//		 age=0;
//		System.out.println("Name ->" + name + "  Age ->" + age); 
//	 }
	 
	 User1(String name, int age)
	 {
		 this.name=name;
		 this.age=age;
		 System.out.println("Name ->" + name + "  Age ->" + age); 
		 
	 }
	
	
}
public class DefaultConstructorDemo {

	public static void main(String[] args) {
		//User1 user=new User1();
		User1 obj=new User1("Alice",20);
		

	}

}
