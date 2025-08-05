package dataHidingExample2;

import dataHidingExample1.LMGEmpDetails;

public class CabService {

	public static void main(String[] args) {
		
		//LMGEmpDetails ed=new LMGEmpDetails();
		//ed.setValues("Mr Robin", "H.No-100 OM Apartment, Near Dwarka Sector 14, Vegas Mall");
		
		
		LMGEmpDetails e=new LMGEmpDetails();
		e.setValues("Miss Ruchi Sharma", "H.No-100 OM Apartment, Near Dwarka Sector 14, Vegas Mall");
		System.out.println("Night Cab Service for ZARA Employee:");
		System.out.println("Epployee List");
		System.out.println();
		System.out.println("Emp Name : "+e.getEmpName()+"\n"+"Emp Address : "+e.getEmpAddress());
		System.out.println();
		e.setValues("Miss Nidhi Gour", "H.No-34 Shalini Apartment, Near Navada Metro Station");
		System.out.println("Emp Name : "+e.getEmpName()+"\n"+"Emp Address : "+e.getEmpAddress());

	}

}
