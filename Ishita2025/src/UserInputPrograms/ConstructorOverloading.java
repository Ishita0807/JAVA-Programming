package UserInputPrograms;

class Car{
	String carModel;
	String carNo;
	
	Car(){
		this.carModel="EV";
		this.carNo="EV102";
	}
	Car(String carModel, String carNo){
		this.carModel=carModel;
		this.carNo=carNo;
	}
	void display() {
		System.out.println("Car Model:"+this.carModel+" ");
		System.out.println("Car No"+this.carNo);
		
	}
}

public class ConstructorOverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car a= new Car();
		a.display();
		Car b =new Car("EV Nexon","WB794475");
		b.display();
	}

}
