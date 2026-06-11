package org.tnsif.cap.c2tc.lamdbaexp;

interface Sayable{  
    public String say();  
}  
public class LambdaWithNoPara{  
public static void main(String[] args) {  
    Sayable s=()->{  
        return "I have nothing to say.";  
    };  
    System.out.println(s.say());  
}  
}  

