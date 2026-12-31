package logicalstmts;
import java.util.Scanner;
public class Dish {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("1.VEG ITEMS");
		System.out.println("2.NON VEG ITEMS");
		System.out.println("Enter Item Type: ");
	    int itemType=sc.nextInt();
	    switch(itemType) {
	    case 1 ->{
	    	System.out.println("VEG DISHES");
	    	System.out.println("1.paneer butter masala - Rs 340");
	        System.out.println("2.Paneer biryani - Rs 450");
	    	System.out.println("3.Mushroom biryani - Rs 299");
	    	
	    	System.out.println("Enter the dish: ");
	    	int vegdish=sc.nextInt();
	    	switch(vegdish) {
	    	case 1 -> System.out.println("Final price of the dish is Rs 340");
	    	case 2 -> System.out.println("Final price of the dish is Rs 450");
	    	case 3 -> System.out.println("Final price of the dish is Rs 299");
	    	default -> System.out.println("Invalid number");
	        }
	    }
	        case 2 ->{
	        	System.out.println("NON-VEG DISHES");
	        	System.out.println("1.Chicken Biryani - Rs 300");
	        	System.out.println("2.Mutton Biryani - Rs 450");
	        	System.out.println("3.Fish Biryani - Rs 380");
	        	System.out.println("4.Prawns Biryani - Rs 470");
	        	
	        	System.out.println("Enter the dish:");
	        	int nonveg=sc.nextInt();
	        	switch(nonveg) {
	        	case 1->System.out.println("Final Price of the dish is: Rs 300");
	        	case 2->System.out.println("Final Price of the dish is: Rs 450");
	        	case 3->System.out.println("Final Price of the dish is: Rs 380");
	        	case 4->System.out.println("Final Price of the dish is: Rs 470");
	        	default->System.out.println("Invalid number");
	        }
	    	
	    }
	    }
		

	}

}
