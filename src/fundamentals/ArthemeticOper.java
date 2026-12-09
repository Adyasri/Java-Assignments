package fundamentals;

public class ArthemeticOper {
	int add(int a,int b) {
		int addition=a+b;
		return addition;
	}
	int sub(int a,int b) {
		int subtract=a-b;
		return subtract;
	}
	
	int mul(int a,int b) {
		int multiply=a*b;
		return multiply;
	}
	int div(int a,int b) {
		int division=a/b;
		return division;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArthemeticOper a1=new ArthemeticOper();
		int result1=a1.add(10, 10);
		System.out.println("Addition:"+result1);
		int result2=a1.sub(result1,10);
		System.out.println("Subtraction:"+result2);
		int result3=a1.mul(result2, 10);
		System.out.println("Multiplication:"+result3);
		int result4=a1.div(result3,10);
		System.out.println("Division:"+result4);
		

	}

}
