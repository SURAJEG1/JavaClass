package objectClass;

public class Employee {
	
	int emp_ID;
	String emp_Name;
	String emp_Designation;
	String emp_Department;
	int emp_Salary;
	
	public void EmpDetails() 
	{
		System.out.println(emp_Name);
		System.out.println(emp_ID);
		System.out.println(emp_Designation);
		System.out.println(emp_Department);
		System.out.println(emp_Salary);
	}
	
	public static void main(String[] args)
	{
		Employee emp1=new Employee();
		emp1.emp_Name="Mr.Rohan";
		emp1.emp_ID=101;
		emp1.emp_Designation="Manager";
		emp1.emp_Department="Admin";
		emp1.emp_Salary=70000;
		emp1.EmpDetails();
		
		
		Employee emp2=new Employee();
		emp2.emp_Name="Mr.Prakesh";
		emp2.emp_ID=102;
		emp2.emp_Designation="IT Manager";
		emp2.emp_Department="Information Technology";
		emp2.emp_Salary=100000;
		emp2.EmpDetails();
		
		
		
	}
	
	
	
	
	
	
	
	

}
