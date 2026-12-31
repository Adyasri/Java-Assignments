package programs;
import java.util.Scanner;

public class SumOfEvenNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number: ");
		int n=sc.nextInt();
		int sum=evenNum(n);
		System.out.println("Sum of Even Numbers is: "+ sum);
		

	}
	static int evenNum(int n) {
		int sumOfEven=0;
		 for(int i=0;i<=n;i++) {
			 if(i%2==0) {
				 sumOfEven=sumOfEven+i;
			 }
		 }
		return sumOfEven;
	}

}
