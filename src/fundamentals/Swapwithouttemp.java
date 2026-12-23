package fundamentals;

public class Swapwithouttemp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1=30;
		int num2=20;
		System.out.println("Before Swapping");
		System.out.println("Num1 is:"+num1);
		System.out.println("Num2 is:"+num2);
		num1=num1+num2;
		num2=num1-num2;
		num1=num1-num2;
		System.out.println("After swapping");
		System.out.println("Num1 is:"+num1);
		System.out.println("Num2 is:"+num2);

	}

}
