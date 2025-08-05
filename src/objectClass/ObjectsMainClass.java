package objectClass;

public class ObjectsMainClass {
	
	
	public static void main(String[] args) 
	
	{
		// Student Class Objects
		// Object 1
		Student obj=new Student(); // Object of Objectone Class.
		obj.tc1();
		obj.tc2();
		obj.sum();
		
		
		// Employee Class Objects
		// Object 2
		Employee emp1=new Employee();
		emp1.emp_Name="Mr.Rohan";
		emp1.emp_ID=101;
		emp1.emp_Designation="Manager";
		emp1.emp_Department="Admin";
		emp1.emp_Salary=70000;
		emp1.EmpDetails();
		
		// Object 3
		Employee emp2=new Employee();
		emp2.emp_Name="Mr.Prakesh";
		emp2.emp_ID=102;
		emp2.emp_Designation="IT Manager";
		emp2.emp_Department="Information Technology";
		emp2.emp_Salary=100000;
		emp2.EmpDetails();
		
		// Object 4
		Employee emp=new Employee();   // Object of Employee Class.
		emp.emp_Name= "Mr. Nitin";
		emp.emp_ID= 103;
		emp.emp_Designation= "Software Test Engineer";
		emp.emp_Department="Information Technology";
		emp.emp_Salary=120000;
		emp.EmpDetails();
		
		
	}
	
	
	

}
