import java.util.Scanner;

public class UserInput {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int x = sc.nextInt();
        System.out.printf("Value of x: %d\n", x);

        System.out.print("Enter a float: ");
        float f = sc.nextFloat();
        System.out.println("Value of f: " + f);

        System.out.print("Enter a double: ");
        double d = sc.nextDouble();
        System.out.println("Value of d: " + d);

        sc.nextLine();

        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        System.out.println("Value of s: " + s);

        sc.close();
    }
}
