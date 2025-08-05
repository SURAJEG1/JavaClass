package objectClass;

public class Omain {

	public static void main(String[] args) {
		
		
		Welcome wc=new Welcome();
		
		//1 No parameter = No return type method object.
		wc.m1();       
		
		
		//2 No parameter = Return type method object
		String s=wc.m2();           // Example 1
		System.out.println(s);     
		System.out.println(wc.m2()); // Example 2
		
		
		
		//3 Takes parameter  =  No return value type object .
		
		wc.m3("Suresh");
		
		
		//4 Takes parameter   = Return value type method object.
		
		String rt=wc.m4("Mohan");  // Example 1
		System.out.println(rt);
		
		System.out.println(wc.m4("Mohan"));  // Example 2
		
		

	}

}
