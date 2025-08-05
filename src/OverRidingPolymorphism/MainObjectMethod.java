package OverRidingPolymorphism;

public class MainObjectMethod {

	public static void main(String[] args) {
		
		Child ch=new Child();
		ch.property();
		ch.marriage();
		
		
		Parent pr=new Parent();
		pr.property();
		pr.marriage();
		
		
		Parent pc=new Child();
		pc.property();
		pc.marriage();
		

	}

}
