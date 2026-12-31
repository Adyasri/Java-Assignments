package programs;

import java.util.Scanner;

public class FactorialUsingRecursion {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		 System.out.println("Enter a number: ");
		 int n=sc.nextInt();
		 
		 int factorial=fact(n);
		 System.out.println("Factorial of a number is: "+factorial);
				 

		}
		static int fact(int n) {
			if(n==0 || n==1) {
				return 1;
			}
		return (n*fact(n-1));
		}


	}


