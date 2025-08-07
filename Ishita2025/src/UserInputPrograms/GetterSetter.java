package UserInputPrograms;

class Bus{
	String carModel;
	String carNo;
	Bus(){
		this.carModel="Electric";
		this.carNo= "F0006";
	}
	public String getCarModel() {
		return carModel;
	}
	public void setCarModel(String carModel) {
		this.carModel=carModel;
	}
	public String getCarNo() {
		return carNo;
	}
	public void setcarNo(String carNo) {
		this.carNo=carNo;
	}
}

public class GetterSetter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bus b=new Bus();
		System.out.println(b.getCarModel()+" "+b.getcarNo());
		b.setCarModel("Fuel");
		b.setcarNo("F0123");
		System.out.println(b.getCarModel()+" "+b.getCarNo());
	}

}
