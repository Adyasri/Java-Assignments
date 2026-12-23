package logicalstmts;
import java.util.Scanner;

public class StdGrades {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the grade of student:");
		int grade=sc.nextInt();
		if(grade>=90 && grade<=100) {
			System.out.println("Grade A");
		}else if(grade>=80 && grade<=89) {
			System.out.println("Grade B");
		}else if(grade>=70 && grade<=79) {
			System.out.println("Grade C");
		}else if(grade>=60 && grade<=69) {
			System.out.println("Grade D");
		}else {
			System.out.println("Fail");
		}	
	}
}
