package org.tnsif.cap.c2tc.keywords;

class Notification //parent class
{
	String message="Default Notification";
}
class PushNotification extends Notification //child class
{
	String message="Push Notification from whatsapp";
	
	void showNotification()
	{
		System.out.println("Child message "+message);
		System.out.println("Parent Message "+super.message);
	}
}


public class SuperWithvariable {

	public static void main(String[] args) {
		PushNotification pn=new PushNotification();
		pn.showNotification();

	}

}
