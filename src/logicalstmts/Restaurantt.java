package logicalstmts;
import java.util.Scanner;
public class Restaurantt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main method started");
		Scanner sc=new Scanner(System.in);
		String yn="";
		
		double total_bill=0;
		do {
			System.out.println("Enter the category");
			String catg=sc.next();
			switch(catg){
				case "veg" -> {
					String vyn="";
					double vegTotalBill=0;
					do {
						System.out.println("Enter the veg item: ");
						String veg=sc.next();
						switch(veg) {
						case "pb"->{
							double pbprice=400.00;
							System.out.println("Paneer Biryani:"+ pbprice);
							vegTotalBill=vegTotalBill+pbprice;
						}
						case "vb" ->{
							double vbprice=499.00;
							System.out.println("VegBiryani:"+vbprice);
							vegTotalBill=vegTotalBill+vbprice;
						}
						case "mb" ->{
							double mbprice=399.00;
							System.out.println("mushrrom biryani:"+mbprice);
							vegTotalBill=vegTotalBill+mbprice;
						}
						default -> System.out.println("Entered item is not available");
						
						}
						System.out.println("Do you want to continue...? click y for yes and clich n for no");
						vyn=sc.next();
					}while(vyn.equalsIgnoreCase("y"));
					System.out.println("Total Veg Price"+vegTotalBill);
					total_bill=total_bill+vegTotalBill;
					System.out.println("****************************");
					System.out.println("Do you want to continue...? click y for yes and clich n for no");
					yn=sc.next();
				}
				case "non-veg" ->{
					String nyn="";
					double non_vegTotalBill=0;
					System.out.println("1.Chicken Biryani");
					do {
					 System.out.println("Enter the non veg item");
					 String item=sc.next();
					 switch(item) {
					 case "chb" ->{
						 double chbBiryaniPrice=700.00;
						 System.out.println("Chicken Biryani: "+chbBiryaniPrice);
						 non_vegTotalBill=non_vegTotalBill+chbBiryaniPrice;
					 }
				     case "mb" -> {
							double mbBiriyaniPrice = 650.00;
							System.out.println("Mutton Biriyani : " + mbBiriyaniPrice);
							non_vegTotalBill = non_vegTotalBill + mbBiriyaniPrice;
						}
						default-> System.out.println("Invalid item");
					 }
					 System.out.println("Do you want to continue...?");
					 
					 nyn=sc.next();
					}while(nyn.equalsIgnoreCase("y"));
					
					System.out.println("Total Non veg Bill : " + non_vegTotalBill);
					System.out.println("**********************************************");
					total_bill = total_bill + non_vegTotalBill;
					System.out.println("Do you want to continue with another category ..? Click Y for Yes N for No");
					yn = sc.next();
					
				}
				default-> System.out.println("Invalid Category");
			}
		}while(yn.equalsIgnoreCase("y"));
		System.out.println(total_bill);

	}

}
