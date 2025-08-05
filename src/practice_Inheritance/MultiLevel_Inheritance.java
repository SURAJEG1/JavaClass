package practice_Inheritance;


// Multilevel Inheritance Example
// Class-1
class GrandParent
{
	int a=100;
	void display()
	{
		System.out.println("GrandParent");
	}
}


// Class-2
class Parents extends GrandParent
{
	int b=200;
	void show() 
	{
		System.out.println("Parent");
	}
}


// Class-3
class Childs extends Parents
{
	int c=300;
	void print() 
	{
		System.out.println("Child");
	}
}



// Main Class & Method
public class MultiLevel_Inheritance {

	public static void main(String[] args) {
		
		Childs child=new Childs();
		child.display();
		child.show();
		child.print();
		System.out.println(child.a);   // Object calling int variable value.
		System.out.println(child.b);   // Object calling int variable value. 
		System.out.println(child.c);   // Object calling int variable value.
		
		// Assign Data in this variable.
		child.a=12;
		child.b=12;
		child.c=12;
		

	}

}
