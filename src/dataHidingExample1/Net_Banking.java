package dataHidingExample1;

import java.util.Scanner;

public class Net_Banking {
	
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Please Enter Username");
		String username=sc.nextLine();
		System.out.println("Please Enter Password");
		String pass=sc.nextLine();
		ICICI_Accounts ac=new ICICI_Accounts();
		ac.getBalance(username, pass);
	
	}
	
	
	

}
