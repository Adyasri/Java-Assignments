package fundamentals;
import java.math.BigInteger;
import java.math.BigDecimal;

public class BigIntegerDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BigInteger bi1=new BigInteger("73466354923034978364");
	    BigInteger bi2=new BigInteger("53846564823873463728");
	    
		System.out.println("LargestNumber : " + bi1.max(bi2));
		System.out.println("Addition : " + bi1.add(bi2));
		System.out.println("Subtraction : " + bi1.subtract(bi2));
		System.out.println("Multiplication : " + bi1.multiply(bi2));
		System.out.println("Division : " + bi1.divide(bi2));
		
		BigDecimal bd1=new BigDecimal("7824638201.7327437437");
	    BigDecimal bd2=new BigDecimal("3827436357.2872394034");
	    System.out.println("LargestNumber : " + bd1.max(bd2));
		System.out.println("Addition : " + bd1.add(bd2));
		System.out.println("Subtraction : " + bd1.subtract(bd2));
		System.out.println("Multiplication : " + bd1.multiply(bd2));
	}

}
