package fundamentals;

public class Static2 {
	static {
		message1();
		message2();
		Static2 obj=new Static2();
		obj.message3();
		obj.message4();
	}
	
	static void message1() {
		System.out.println("Stack method 1");
		
	}
	static void message2(){
		System.out.println("static method 2");
	}
	void message3() {
		System.out.println("Instace method 1");
		
	}
	void message4() {
		System.out.println("Instance method 2");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	}

}
