package practice_AbstractClass3;

public class ObjectMainClass {

	public static void main(String[] args) {
		
		Bike b=new Bike();
		System.out.println("Wheels "+ b.getWheels());
		System.out.println("Top Speed "+ b.topSpeed());
		System.out.println("Bike Colour "+ b.colour());
		
		Auto a=new Auto();
		System.out.println("Wheels "+ a.getWheels());
		System.out.println("Top Speed "+ a.topSpeed());
		System.out.println("Auto Colour "+ a.colour());
		
		
		Car c=new Car();
		System.out.println("Wheels "+ c.getWheels());
		System.out.println("Top Speed "+ c.topSpeed());
		System.out.println("Car Colour "+ c.colour());
		
		

	}

}
