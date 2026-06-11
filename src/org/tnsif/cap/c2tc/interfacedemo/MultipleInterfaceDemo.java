package org.tnsif.cap.c2tc.interfacedemo;

interface Camera
{
	void takePhoto();
}
interface MusicPlayer
{
	void playMusic();

}
class SmartPhone1 implements Camera , MusicPlayer
{

	@Override
	public void playMusic() {
		System.out.println("Palying a music with the smartphone ");
		
		
	}

	@Override
	public void takePhoto() {
		
		System.out.println("Taking a photo with the smartphone camera ");
	}
	
}
public class MultipleInterfaceDemo {

	public static void main(String[] args) {
		SmartPhone1 obj=new SmartPhone1();
		obj.playMusic();
		obj.takePhoto();

	}

}
