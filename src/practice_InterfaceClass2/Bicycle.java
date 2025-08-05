package practice_InterfaceClass2;


public interface Bicycle 
{
	int length=10;       // final & static (Default, not need to define) 
	int width=12;        // final & static (Default, not need to define)
	
	// This is not implemented methods.
	void applyBreak();   // "abstract" method (This is unimplemented method)
	void speed();        // "abstract" method (This is unimplemented method)
	
	
	//This is implemented method
	default void seatType() // "default" (method is allowed in "interface")
	{
		System.out.println("Two Seater Cycle - 'default method'");
	}
	
	
	// This is implemented method
	static void gearType()   // "static" (method is allowed in "interface")
	{
		System.out.println("Gear is not assemple in this cycle - 'static method'");
	}

}





class HeroCycle implements Bicycle{

	// "public" access modifier need to allocated in this method. 
	public void applyBreak()
	{
		System.out.println("Apply Both Bread - 'abstract method'");
	}
	
	// "public" access modifier need to allocated in this method. 
	public void speed()
	{
		System.out.println("HerroCycle Maximum Speed Up To 20 KMPH - 'abstract method'");
	}
	
	
}


	
	class BicycleMainObject{
	public static void miain(String[] args) 
	{
		// Scenario-1
		//HeroCycle hc=new HeroCycle();
		//hc.applyBreak();      // abstract 
		//hc.speed();           // abstract 
		//hc.seatType();        // default
		//Bicycle.gearType();   // static method can directly access from interface using [interface name.staticmethod();].
		
		//Scenario-2
		Bicycle bc=new HeroCycle();
		bc.applyBreak();      // abstract
		bc.speed();           // abstract
		bc.seatType();        // default
		Bicycle.gearType();   // static method can directly access from interface using [interface name.staticmethod();].
		
		System.out.println(Bicycle.length * Bicycle.width);  // Accessing static variables directly.
		
	
	
	}
	

}






