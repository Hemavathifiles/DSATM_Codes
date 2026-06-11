package org.tnsif.cap.c2tc.oops;


class Device
{
	void deviceType()
	{
		System.out.println("Iam an eletronic device");
	}
}
class Phone extends  Device
{
	void brand()
	{
		System.out.println("Brand : samsung");
	}
}
class SmartPhone extends Phone
{
	void features()
	{
		System.out.println("Features : Touchscreen , Camera ,Internet");
	}
}

public class MultiLevelInheritance {

	public static void main(String[] args) {
		SmartPhone smart =new SmartPhone();
		smart.deviceType();
		smart.brand();
		smart.features();
		
	}

}
