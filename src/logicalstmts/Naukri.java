package logicalstmts;
import java.util.Scanner;

public class Naukri {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main method started");
		Scanner  sc = new Scanner(System.in);
		System.out.println("Enter your Full Name:");
		String name=sc.nextLine();
		System.out.println("what is your passed out year:");
		int passedYear=sc.nextInt();
		if(passedYear>=2024) {
			System.out.println("okay!! lets continue");
			System.out.println("Do you have any backlogs??");
			boolean backlogInfo=sc.nextBoolean();
			if(!backlogInfo) {
				System.out.println("Okay!!");
			    System.out.println("Enter your CGPA");
			    double cgpa=sc.nextDouble();
			    if(cgpa>=6.5 && cgpa<10) {
			    	System.out.println("You are eligible to apply");
			    	System.out.println("Are you a fresher");
			    	boolean fresher=sc.nextBoolean();
			    	if(fresher) {
			    		System.out.println("okay!!");
			    		System.out.println("which language you are good at?");
			    		String lang=sc.next();
			    		if(lang.equals("java")) {
			    			System.out.println("You are selected");
			    			System.out.println("what is you salary expectation");
			    			double sal=sc.nextDouble();
			    			if(sal<=1000000) {
			    				System.out.println("okay we will offer");
			    				System.out.println("Do u have any questions?");
			    				String que=sc.next();
			    				if(que.equals("no")) {
			    					System.out.println("okay we will let you know about your offer letter");
			    				}
			    				else {
			    					System.out.println("okay let me know");
			    				}
			    			}
			    			else {
			    				System.out.println("Sorry we cannot offer more than 1000000");
			    			}
			    		}
			    		else {
			    			System.out.println("Sorry you are rejected");
			    		}
			    	}
			    	else {
			    	    System.out.println("sorry we are looking for freshers");
			    	}
			    }
			    else {
			    	System.out.println("You are not eligible to apply");
			    }
			}
			else {
				System.out.println("Sorry we are trying to take in who are not having any active backlogs");
			}
		}
		else {
			System.out.println("Sorry we are looking for passed outs after 2023");
		}

	}

}
