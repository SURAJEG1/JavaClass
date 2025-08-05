package practice_Polymorphism;


class Poly1
{
	public void sum(int a)
	{
		System.out.println("Helo I am 'integer' argument sum");
	}
	
	public void sum(float a) 
	{
		System.out.println("Helo I am 'float' argument sum");
	}
	
	public void sum (String a) 
	{
		System.out.println("Hello I am 'String' argument sum");
	}
	
	
}



// This is main method class
public class Exam2PolyMorphism {
// This is main method
	public static void main(String[] args) 
	{
		Poly1 p=new Poly1();
		p.sum(13);
		p.sum(5.6f);
		p.sum("Inheritance");
		

	}

}
