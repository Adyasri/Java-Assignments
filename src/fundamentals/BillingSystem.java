package fundamentals;

public class BillingSystem {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		byte itemCount=5;
		double itemPrice=150;
		int discount=20;
		char grade='A';
		double exactDiscount=discount;
		double subtotal=itemCount*itemPrice;
		double finalBill=(subtotal-(subtotal*exactDiscount/100));
		int roundedBill=(int) finalBill;
		int gradeCode=(int) grade;
		System.out.println("Finalbill is : "+ finalBill);
		System.out.println("Roundedbill is : "+ roundedBill);
		System.out.println("Gradecode is : "+ gradeCode);
		
		

	}

}
