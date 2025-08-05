package practice_Polymorphism;


class Poly
{

	public void m1(int a,float f) // Method-1 ..... Parameter is different 
	{
		System.out.println("Hello I am int float method");
	}
	
	
	public void m1(float f, int a) // Method-2 ...... Parameter is different
	{
		System.out.println("Hello I am float int method");
	}
	
}




// This is main method

public class Exam1PolyMorphism {

	// This is main object class
	public static void main(String[] args) 
	{
		
		Poly p=new Poly();
		p.m1(6,6.5f);  // int-float
		//p.m1(6.6f,6);  // float-int method
		//p.m1(5, 5);  // Reference is ambiguous
		//p.m1(5.5f,5.5f); // No matching method
		
		
		
		
		
		

	}

}
