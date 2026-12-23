package logicalstmts;
import java.util.Scanner;

public class LeapYear {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("ENTER YEAR: ");
		int year=sc.nextInt();
		if(year%4==0) {
			System.out.println("It is a leap year");
			if(year%100==0) {
				System.out.println("It is a leap year");
				if(year%400==0) {
					System.out.println("It is a leap year");
				}else {
					System.out.println("It is not a leap year");
				}
			}else {
				System.out.println("It is not a leap year");
			}
		}else {
			System.out.println("It is not a leap year");
		}		
	}
}
