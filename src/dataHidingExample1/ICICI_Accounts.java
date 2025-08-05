package dataHidingExample1;

public class ICICI_Accounts {
	
	private int acBalance=40000;
	private int lastTransaction=1200;
	String userID="ICICSURAJ";
	String password="Welcome@1";
	
	
	
	public void getBalance(String username,String pass) 
	{
		if(userID.equals(username) && password.equals(pass)) 
		{
			System.out.println("Last Transaction "+lastTransaction);
			System.out.println("Balance is "+acBalance);
		}
		
		
		else
		{
			System.out.println("Username/Password is incorrect please try later");
		}
		
	}
	
	
	
	

}
