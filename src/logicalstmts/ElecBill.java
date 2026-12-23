package logicalstmts;
import java.util.Scanner;

public class ElecBill {

	public static void main(String[] args) {
		System.out.println("Main method Started");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the units consumed: ");
	    double x=sc.nextDouble();
	    Double bill;
		if(x<=50) {
            bill=x*0.50;
		}else if(x>=51 && x<=150) {
			bill= 50*0.50+(x-50)*0.75;
		}else if(x>=151 && x<=250) {
		    bill=(50*0.50)+(100*0.75)+((x-150)*1.20);
		}else {
			bill= (50*0.50)+(100*0.75)+(100*1.20)+((x-250)*1.50);
		}
		System.out.println("Electricity bill is:"+ bill);
	}

}
