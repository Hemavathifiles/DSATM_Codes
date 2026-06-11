package org.tnsif.cap.c2tc.oops;

abstract class MaheshDemo
{
	public void calling()
	{
		System.out.println("Calling");
	}
	public abstract void AIIntegration();
	public abstract void SatelliteComm();
	public abstract void HealthMonitoring();
	
}

abstract class RameshDemo extends MaheshDemo

{
	@Override
	public void AIIntegration() {
	System.out.println("Phone has AIIntegration ");
		
	}
	public abstract void SatelliteComm(); 
	public abstract void HealthMonitoring();
	
}

class SureshDemo extends RameshDemo 
{

	@Override
	public void SatelliteComm() {
	System.out.println("Phone has SatelliteComm ");
		
	}

	@Override
	public void HealthMonitoring() {
		System.out.println("Phone has HealthMonitoring ");
		
	}
	
}

public class AbstractionDemo {

	public static void main(String[] args) {
		MaheshDemo obj=new SureshDemo();
		obj.calling();
		obj.AIIntegration();
		obj.SatelliteComm();
		obj.HealthMonitoring();
	}

}
