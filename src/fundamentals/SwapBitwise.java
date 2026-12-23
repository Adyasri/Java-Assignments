package fundamentals;
import java.util.Scanner;

public class SwapBitwise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a value:");
		int a=sc.nextInt();
		System.out.println("Enter b value:");
		int b=sc.nextInt();
		System.out.println("Before Swapping");
		System.out.println("A value is:"+a);
		System.out.println("B value is:"+b);
		a=a^b;
		b=a^b;
		a=a^b;
		System.out.println("After Swapping");
		System.out.println("A value is : "+a);
		System.out.println("B value is : "+b);
	}

}
