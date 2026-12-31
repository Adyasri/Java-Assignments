package programs;
import java.util.Scanner;
public class PtiveandNtive {
void main(String[] args) {
   Scanner sc=new Scanner(System.in);
   System.out.println("Enter a number: ");
   int n=sc.nextInt();
   PtiveandNtive m=new PtiveandNtive();
   m.pntive(n);

 }
void pntive(int n) {
	 if(n>0) {
		 System.out.println(n+" is a Positive Number");
	 }else if(n<0) {
		 System.out.println(n+" is a Negative Number");
	 }else {
		 System.out.println("Number is zero");
	 }
 }

}
