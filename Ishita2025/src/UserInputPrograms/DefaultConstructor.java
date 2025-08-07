package UserInputPrograms;

class Employee{
	String fname;
	String lname;
	Employee(){
		this.fname="Anonymous";
		this.lname="Anonymous";
	}
}

public class DefaultConstructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp=new Employee();
		System.out.println(emp.fname+" "+emp.lname);
	}
}
