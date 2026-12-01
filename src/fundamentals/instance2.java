package fundamentals;

public class instance2 {
    static void message1() {
		System.out.println("Stack method 1");
		message2();	
	}
	static void message2(){
		System.out.println("static method 2");
	}
	void message3() {
		System.out.println("Instace method 1");
		message4();
		
	}
	void message4() {
		System.out.println("Instance method 2");
		message1();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		instance2 a=new instance2();
		a.message3();
		System.out.println("main method");

	}

}
