package practice_InterfaceClass2;

public class MoterCycleMain {

	public static void main(String[] args) {
		
		
		Activa ac=new Activa();
		System.out.println(ac.scooterTechnology());
		
		
		MoterCycle mc=new Chetak();
		System.out.println(mc.scooterTechnology());
		
		
		OLA ol=new OLA();
		System.out.println(ol.scooterTechnology());
		

	}

}
