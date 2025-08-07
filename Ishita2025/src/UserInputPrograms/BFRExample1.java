package UserInputPrograms;
import java.io.*;
public class BFRExample1 {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		BufferedReader reader= new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter your name: ");
		String name= reader.readLine();
		
		System.out.println("The name is: "+name);
		System.out.println("Enter a word ");
		int a= reader.read();
		System.out.println("The ASCII value is "+a);
		reader.readLine();
		System.out.println("Enter integer number");
		int num=Integer.parseInt(reader.readLine());
		System.out.println("The value is "+num);
		System.out.println("Enter float number");
		float f=Float.parseFloat(reader.readLine());
		System.out.println("The value is "+f);
		System.out.println("Enter double number");
		double d=Double.parseDouble(reader.readLine());
		System.out.println("The value is "+d);
		

	}

}
