package logicalstmts;
import java.util.Scanner;

public class VoteEligibility {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main Method Started");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your age:");
		int age=sc.nextInt();
		if(age>=18) {
			System.out.println("You are eligible to vote");
			if(age>=60) {
				System.out.println("You are qualified for senior citizen benefits");
			}
		}else {
			System.out.println("You are not eligible to vote");
		}

	}

}
