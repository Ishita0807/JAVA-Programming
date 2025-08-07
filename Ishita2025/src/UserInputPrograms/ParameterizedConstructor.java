package UserInputPrograms;

class Teacher {
	String fname;
	String lname;
	Teacher(String fname, String lname) {
		this.fname = fname;
		this.lname = lname;
	}
	void display() {
		System.out.println("Display: " + this.fname + " " + this.lname);
	}
}

public class ParameterizedConstructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Teacher t = new Teacher("ABC", "XYZ");
		System.out.println(t.fname + " " + t.lname);
		t.display();
	}
}
