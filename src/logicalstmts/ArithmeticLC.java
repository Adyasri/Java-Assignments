package logicalstmts;
import java.util.Scanner;

public class ArithmeticLC {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String yn="";
		do {
			System.out.println("Enter a number: ");
			int a=sc.nextInt();
			System.out.println("Enter another number: ");
			int b=sc.nextInt();
			System.out.println("Enter the operator: ");
			String op=sc.next();
			switch(op) {
			case "+" -> System.out.println(a+b);
			case "-" -> System.out.println(a-b);
			case "*" -> System.out.println(a*b);
			case "/" -> System.out.println(a/b);
			case "%" -> System.out.println(a%b);
            default -> System.out.println("Invalid operator");
			}
			System.out.println("Do you want to continue..? click Y for yes and N for no");
			yn=sc.next();
		}
		while(yn.equalsIgnoreCase("y"));
		System.out.println("Exit from the Calculation");
		sc.close();

	}

}
