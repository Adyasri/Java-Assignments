package programs;
import java.util.Scanner;

public class Multiplication {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=sc.nextInt();
		Multiplication m=new Multiplication();
		m.multi(n);
	}
	static void multi(int n) {
		for(int i=1;i<=10;i++) {
			System.out.println(n+"*"+i+"="+(n*i));
		}
	}
	
}
