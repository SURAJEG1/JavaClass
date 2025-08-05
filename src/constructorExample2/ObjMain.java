package constructorExample2;

public class ObjMain {

	public static void main(String[] args) {
		
		// Student Class Object1
		Student s1=new Student("Rohan", 101, 14, "9th");
		System.out.println(s1.Name+" "+s1.Roll_No+" "+s1.Age+" "+s1.Class);
		System.out.println();
		
		// Student class Object2
		Student s2=new Student("Mohit", 102, 14, "9th");
		System.out.println(s2.Name+" "+s2.Roll_No+" "+s2.Age+" "+s2.Class);
		System.out.println();
		
		// Employee Class Object1
		Employee emp=new Employee("Suraj", 1035072, 35, "Information Technology");
		System.out.println(emp.Name+" "+emp.EmpID+" "+emp.Age+" "+emp.Department);
		System.out.println();
		
		// Employee class Object2
		Employee emp1=new Employee("Akshita", 1108076, 28, "Visual Merchandiser");
		System.out.println(emp1.Name+" "+emp1.EmpID+" "+emp1.Age+" "+emp.Department);
		
		
		

	}

}
