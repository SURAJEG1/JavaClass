package constructorExample1;

public class ObjMain {

	public static void main(String[] args) {
		
		School2ndClass sc1=new School2ndClass(101, "Rohan");   // Set Parameter int=101, String=Rohan.
		School2ndClass sc2=new School2ndClass(102,"John");     // Set Parameter int=102, String=John.
		
		
		System.out.println(sc1.roll+" "+sc1.name);   // Print Statement Object-1
		System.out.println(sc2.roll+" "+sc2.name);   // Print Statement Object-2 

	}

}
