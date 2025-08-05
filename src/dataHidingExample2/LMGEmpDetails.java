package dataHidingExample2;

public class LMGEmpDetails {
	
	
	private int empId;
	private String empName;
	private String empDepartment;
	private String empAddress;
	String userID="ZARAEMP_OLA";
	String password="Welcome@1";
	
	public void setValues(String emp_name,String emp_address)
	{
		empName = emp_name;
		empAddress = emp_address;
	}
	 	
	public String getEmpName()
	{
		return empName;
	}
	
	public String getEmpAddress() 
	{
		return empAddress;
	}
	
	
	
	
	

}
	
	
	
	
	
	


