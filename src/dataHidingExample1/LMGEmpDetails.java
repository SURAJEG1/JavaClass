package dataHidingExample1;

public class LMGEmpDetails {
	
	private int empId;
	private String empName;
	private String empDepartment;
	private String empAddress;
	
	public void setValues(String emp_name,String emp_address)
	{
		//empName.equals(emp_name);
		//empAddress.equals(emp_address);
		
		empName=emp_name;
		empAddress=emp_address;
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


class CabService{
	public static void main(String[] args) 
	{
		LMGEmpDetails ed=new LMGEmpDetails();
		ed.setValues("Mr Robin", "H.No-100 OM Apartment, Near Dwarka Sector 14, Vegas Mall");
		System.out.println("Emp Name :"+ed.getEmpName()+"\n"+"Emp Address :"+ed.getEmpAddress());
		
	}
	
	
	
}