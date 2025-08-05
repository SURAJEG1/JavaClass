package objectClass;

public class Student {

	
	String Name="Aaryan";                // Variables
	String Class="10th";
	int Age=15;
	int RoleNo=112200;
	
	
	int BookQty=5;                       // Variables
	String Subject1="English";
	String Subject2="Hindi";
	String Subject3="Mathematics";
	String Subject4="Social Science";
	String Subject5="History";
	
	
	public void tc1()                    // Normal Method
	{
		System.out.println("Student Details");
		System.out.println(Name);
		System.out.println(Class);
		System.out.println(Age);
		System.out.println(RoleNo);
	}
	
	
	public void tc2()                    // Normal Method
	{
		System.out.println("10th Class Book Details");
		System.out.println(Subject1);
		System.out.println(Subject2);
		System.out.println(Subject3);
		System.out.println(Subject4);
		System.out.println(Subject5);
	}
	
	
	
	public void sum()                    // Method
	{
		System.out.println("Total Number of Books" + BookQty);
	}
	
	
	
	
	public static void main(String[] args)     // Main Method 
	{
		Student st=new Student();             // Object of Student Class.
		st.tc1();                             // Object Method Calling.
		st.tc2();                             // Object Method Calling.
	}
	
	
	

}
