package UserInputPrograms;
import java.io.DataInputStream;
import java.io.IOException;
public class DataInputStreamExample {
	@SuppressWarnings("deprecation")

	public static void main(String[] args) throws NumberFormatException, IOException {
		// TODO Auto-generated method stub
		DataInputStream d=new DataInputStream(System.in);
		
		System.out.println("Enter integer number");
		int num=Integer.parseInt(d.readLine());
		System.out.println(num);
		System.out.println("Enter float number");
		float f=Float.parseFloat(d.readLine());
		System.out.println(f);
		System.out.println("Enter double number");
		double t=Double.parseDouble(d.readLine());
		System.out.println(t);
	}

}
