package practice_Polymorphism;

public class OverLoading {
	
	// Method Overloading
	
int a=90; int b=100;
	
	void sum()       // exam-2   (No Parameter)
	{
		System.out.println(a+b);
	}
	
	
	void sum(int x, int y)   // exam-2     (Two Parameters)
	{
		System.out.println(x+y);
	}
	
	
	void sum (int x, double y)    // exam-3   (Two Parameters)
	{
		System.out.println(x+y);
	}
	
	
	void sum (double x, int y)    // exam-4  (Two Parameters)
	{
		System.out.println(x+y);
	}
	
	
	void sum (int a, int b, int c)  // exam-5 (Three Parameters)
	{
		System.out.println(a+b+c);
	}	
	
	
	

}
