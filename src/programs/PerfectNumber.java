package programs;
import java.util.Scanner;

public class PerfectNumber {
	boolean ispfNumber(int n) {
		boolean status=false;
		int sum=0;
		for(int i=1;i<=n/2;i++) {
			if(n%i==0) {
				sum=sum+i;
			}
		}
		if(sum==n) {
			status=true;
		}
		return status;
		}
        void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number: ");
		int n=sc.nextInt();
		
		boolean flag=ispfNumber(n);
		if(flag) {
			System.out.println(n +" is a perfect number");
		}else {
			System.out.println(n +" is not a perfect number");
		}
		
		

	}
}
