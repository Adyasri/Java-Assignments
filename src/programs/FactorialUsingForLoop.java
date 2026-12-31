package programs;

import java.util.Scanner;

public class FactorialUsingForLoop {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		int n=sc.nextInt();
		  
		int factorial=fact(n);
		System.out.println("Factorial of a number: "+factorial);
		

		}
		static int fact(int n) {
			int f=1;
			for(int i=n;i>=1;i--) {
				f=f*i;
			}
			return f;
			
		}

	}


