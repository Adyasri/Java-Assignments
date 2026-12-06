package fundamentals;

public class MobilePurchase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int price=15000;
		long bankbal=5000000000L;
		float GST=18.5F;
		double discount=12.5;
		double discountAmount=price*discount/100;
		double priceafterdiscount=price-discountAmount;
		double gstAmount=priceafterdiscount*GST/100;
		double finalprice=priceafterdiscount+gstAmount;
		System.out.println("mobile price:"+price);
		System.out.println("Bank Balance:"+bankbal);
		System.out.println("GST Percentage:"+GST);
		System.out.println("Discount Percentage:"+discount);
		System.out.println("Discount Amount"+discountAmount);
		System.out.println("GST Amount:"+gstAmount);
		System.out.println("Final Price:"+finalprice);
	}

}
