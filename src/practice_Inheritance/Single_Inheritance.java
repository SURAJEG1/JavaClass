package practice_Inheritance;


// Example of single Inheritance.
class Parent
{
	int a=100;
	void display() 
	{
		System.out.println("Parent");
	}
}

//Example of single Inheritance.
class Child extends Parent
{
	int b=200;
	void show()
	{
		System.out.println("Child");
	}
}


//Example of single Inheritance.
public class Single_Inheritance {

	public static void main(String[] args) {
	
		Child child=new Child();
		child.display();
		child.show();
		System.out.println(child.a);
		System.out.println(child.b);
		

	}

}
