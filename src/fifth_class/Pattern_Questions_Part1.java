package fifth_class;

public class Pattern_Questions_Part1 {

	public static void main(String[] args) {
		// Print the pattern solid rectangle.
//		   ****
//		   ****
//		   ****
//		   ****
//		   ****
		
		int n = 5;
		int m = 7;
//		
//		// Outer loop
//		for(int i=1; i<=n; i++) {
//			
//			for(int j=1; j<=m; j++) {
//				System.out.print("*");
//			}
//			System.out.println();
//		}
		
		
		// Print the pattern Hollow Rectangle/
//		*****
//		*   * 
//		*   *
//		*   *
//		*****
		
		
		// outer loop
		
		for(int i=1; i<=n; i++) {
		
		//Inner loop
		for(int j=1; j<=m; j++) {
			
			// cell -> (i,j)
			
			if(i == 1 || j == 1 || i == n || j ==m ) {
				System.out.print("*");
			} else {
				System.out.print(" ");
			}
		
		}
		System.out.println();
		
		}
	
//	int n = 4;
//	//Outer loop
//	for(int i=1; i<=n; i++) {
//		// Inner loop
//		for(int j=1; j<=i; j++) {
//			System.out.print("*");
//		}
//		System.out.println();
//	}
		
		
//		int n = 4;
//		int m = 5;
		
		
	}
	
			
	
}
