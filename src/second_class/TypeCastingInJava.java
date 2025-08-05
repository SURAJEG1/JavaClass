package second_class;

public class TypeCastingInJava {
	
	public static void main(String[] args) 
	{
		/*Type casting is a process in which we converts a data type into another data type 
		its happens automatically and manually
		*/
		
		// Implicit type casting (Manually)
		// Wide type casting
		// Automatic type casting (Its done by compiler)
		
		System.out.println("Byte max value " +Byte.MAX_VALUE);
		System.out.println( "Byte min balye "+Byte.MIN_VALUE);
		
		System.out.println("Short max value " +Short.MAX_VALUE);
		System.out.println( "short min balye "+Short.MIN_VALUE);
		
		System.out.println("int max value " +Integer.MAX_VALUE);
		System.out.println( "int min balye "+Integer.MIN_VALUE);
		
		System.out.println("Long max value " +Long.MAX_VALUE);
		System.out.println( "Long min balye "+Long.MIN_VALUE);

		
	// Example- 
		//byte b=10;     // Small to large done by automatically but large to short done by manually.
		//short s=b;     // Wrong data is called by Garbage
		//System.out.println(b);
		//System.out.println(s);
		
	// It is known as widening type casting/type promotion.
		
		
		short s=30;        // Automatic type casting done by compiler.
		byte b=(byte)s;    // Manual type casting is done by programmer.
		
		System.out.println(b);
		
		
		
	}
	
	
	
	

}
