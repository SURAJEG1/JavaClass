package practice_Inheritance;

class Parent1
{
	void display(int a) 
	{
		System.out.println(a);
	}
}


class Child1 extends Parent1
{
	void show(int b)
	{
		System.out.println(b);
	}
	
}


class Child2 extends Parent1
{
	void print(int c) 
	{
		System.out.println(c);
	}
}



class Child3 extends Parent1
{
	void details(int d) 
	{
		System.out.println(d);
	}
	
}





// Main Class & Method
public class Hierachical_Inheritance {

	public static void main(String[] args) {
		
		Child1 ch1=new Child1();
		ch1.display(100);
		ch1.show(200);
		
		
		Child2 ch2=new Child2();
		ch2.display(100);
		ch2.print(300);
		
		
		Child3 ch3=new Child3();
		ch3.display(100);
		ch3.details(400);
		
	}

}
