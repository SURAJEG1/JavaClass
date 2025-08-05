package third_class;

import java.util.*;

public class SwitchStatement {

	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
//		int button = sc.nextInt();
//		
//		
//		if (button ==1) {
//			System.out.println("Hello");
//		}else if (button ==2) {
//			System.out.println("Namaste");
//		}else if (button ==3) {
//			System.out.println("Bonjur");
//		}else {
//			System.out.println("Invalid button");
//		}
		
		
		Scanner sc = new Scanner(System.in);
		int button = sc.nextInt();
		
		
		switch(button) {
		case 1 : System.out.println("Hello");
		break;
		case 2 : System.out.println("Namaste");
		break;
		case 3 : System.out.println("Bonjour");
		break;
		default : System.out.println("Invalid button");
		
		
		}
		
		
	}

}
