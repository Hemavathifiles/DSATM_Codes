package org.tnsif.cap.c2tc.StaticDemo;

class PaymentGateway
{
	static void showSupportedBank()
	{
		System.out.println("Supported Banks : SBI , HDFC,ICICI,Axis");
	}
}
public class StaticOnMethod {

	public static void main(String[] args) {
		PaymentGateway.showSupportedBank(); //no object required

	}

}
