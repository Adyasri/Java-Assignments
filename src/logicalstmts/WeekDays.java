package logicalstmts;
import java.util.Scanner;

public class WeekDays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int day=sc.nextInt();
		switch(day) {
		case 1 -> System.out.println("Today is Monday");
		case 2 -> System.out.println("Today is Tuesday");
		case 3 -> System.out.println("Today is Wednesday");
		case 4 -> System.out.println("Today is Thursday");
		case 5 -> System.out.println("Today is Friday");
		case 6 -> System.out.println("Today is Saturday");
		case 7 -> System.out.println("Today is Sunday");
		default -> System.out.println("Invalid Number");
		
		}
		sc.close();

	}

}
