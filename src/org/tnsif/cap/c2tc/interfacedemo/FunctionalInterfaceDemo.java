package org.tnsif.cap.c2tc.interfacedemo;

class EmailNotification implements NotificationService
{

	@Override
	public void notifyUser(String message) {
		System.out.println("Sending Email "+message);
		
	}
	
}
class SMSNotification implements NotificationService
{

	@Override
	public void notifyUser(String message) {
		System.out.println("Sending SMS "+message);
		
	}
	
}
public class FunctionalInterfaceDemo {

	public static void main(String[] args) {
		NotificationService emailservice=new EmailNotification();
		NotificationService smsnotifi=new  SMSNotification();
		
		emailservice.notifyUser("Assignment Uploaded");
		smsnotifi.notifyUser("Class at 10am");
	}

}
