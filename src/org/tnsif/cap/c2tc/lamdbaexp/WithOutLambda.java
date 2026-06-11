package org.tnsif.cap.c2tc.lamdbaexp;
interface Drawablee{  
    public void draw();  
}  
class test implements Drawablee {
	int width =10;
	public void draw(){System.out.println("Drawing "+width);
	}  
};  
public class WithOutLambda {
	public static void main(String[] args) {    
        //without lambda, Drawable implementation using test class  
    	Drawablee d = new test();
        d.draw();  
    }  
}
