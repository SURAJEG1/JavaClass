package second_class;

public class Explicit_Narrow_Manual_TypeCasting {
	
	public static void main(String[] args) 
	{
		
		// double -> float -> long -> int -> char -> short -> byte
		
		// it is done by programmer manually
		
		// We can do explicit type casting there might changes of data loss.
		// Big to Small = data loss.
		
		int a=10121;
		byte b=(byte)a;
		
		System.out.println(a);
		System.out.println(b);
		
		
	}
	
	

}
