package programs;
import java.util.Scanner;

public class EvenOrOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=sc.nextInt();
		System.out.println("Even numbers are:");
		for(int i=1;i<=n;i++) {
			if(i%2==0) {
				System.out.print(i+" ");
			}
				
		}
		System.out.println("\nOdd numbers are:");
		for(int i=1;i<=n;i++) {
			if(i%2!=0) {
				System.out.print(i+" ");
			}
		}

	}

}
