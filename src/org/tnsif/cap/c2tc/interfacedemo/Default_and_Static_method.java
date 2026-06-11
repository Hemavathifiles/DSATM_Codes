package org.tnsif.cap.c2tc.interfacedemo;

interface Vehicle
{
	void start();
	void stop();
	int Max_speed=120;
	
	default void repair()
	{
		System.out.println("Vehicle is being repaired");
	}
	static void checkMaintaince()
	{
	   System.out.println("Vehicle maintaince taken care here");	
	}
}

class Car implements Vehicle
{
	private String model;
	

	public Car(String model) {
		super();
		this.model = model;
	}

	@Override
	public void start() {
		System.out.println("Car "+ model + "is starting");
	}

	@Override
	public void stop() {
		System.out.println("Car "+ model + "is stopping");
		
	}
	
}





public class Default_and_Static_method {

	public static void main(String[] args) {
		Vehicle car=new Car("KIA");
		
		car.start();
		car.stop();
		car.repair();
		
		 Vehicle.checkMaintaince();
		 

	}

}
