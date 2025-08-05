package third_class;

import java.util.*;

public class ConditionalStatement_If_else {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		// Example 1
		//  int age = sc.nextInt();
		
		/*if(age > 18) {
			
			System.out.println("Audult");
			
		} else {
			System.out.println("Not Audult");
		}
		*/
		
		// Examele 2
		
		/*int x = sc.nextInt();
		
		
		if (x % 2 == 0) {
			
			System.out.println("Even");
			
		}else {
			System.out.println("Odd");
		} 
		*/
		
		// Example 3 "else if"
		
		int a = sc.nextInt();
		int b = sc.nextInt();
		
		if(a == b) {
			System.out.println("Equal");
			
		}else {
			if(a>b) {
				System.out.println("a is grater");
				
			}else {
				System.out.println("a is lesser");
			} 
		}
		
	
	
		
	}
	

}
