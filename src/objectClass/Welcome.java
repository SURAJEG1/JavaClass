package objectClass;

public class Welcome {

	
	//1 No parameter        No return value,
	
	public void m1()
	{
		System.out.println("Hello.....");	
	}
	
	
	//2 No parameter        Return value.
	
	public String m2()
	{
		return("Hello how are you?");
	}
	
	
	
	//3 Takes parameter     No return value.
	
	
	public void m3(String name)
	{
		System.out.println("Hello " + name);
	}
	
	
	   
	//4 Takes parameter     Return value.
	
	public String m4(String name) 
	{
		return("Hello " +name);
	}
	
	
	
	
	
	
	
}
