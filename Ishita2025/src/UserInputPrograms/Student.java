public class Student {

	String fname;
	String lname;

	Student(){
		this.fname="Anonymous";
		this.lname="Anonymous";
		
	}

	Student(String fname){
		this.fname=fname;
		this.lname="Anonymous";
	}
	
	Student(String fname,String lname){
		this.fname=fname;
		this.lname=lname;
	}
	
	public String getFname() {
		return fname;
	}
	
	public void setFname(String fname) {
		this.fname= fname;
	}
	
	public String getlname() {
		return lname;
	}
	
	public void setLname(String lname) {
		this.lname= lname;
	}
	
	public static void main(String[] args) {
		System.out.println("Default constructor");
		Student Sayan=new Student();
		System.out.println("fname: "+Sayan.fname);
		System.out.println("lname: "+Sayan.lname);
		
		System.out.println("Parameterized constructor");
		Student Sayani=new Student("Sayani");
		System.out.println("fname: "+Sayani.fname);
		System.out.println("lname: "+Sayani.lname);
		
		System.out.println("2 Parameterized constructor");
		Student Ritam=new Student("Ritam","Pal");
		System.out.println("fname: "+Ritam.fname);
		System.out.println("lname: "+Ritam.lname);
		
		Sayani.setLname("Sinh");
		System.out.println(Sayani.getFname()+" "+Sayani.getFname()+" "+Sayani.getLname());
		Sayani.setLname("Sinha");
		System.out.println(Sayani.getFname()+" "+Sayani.getFname()+" "+Sayani.getLname());
	}
}
		