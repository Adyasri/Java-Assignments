package fundamentals;

public class StaticAndInstance {
	static void message() {
		System.out.println("Stack method 1");
	}
	static void message1() {
		System.out.println("Stack method 2");
	}
	void message2(){
		System.out.println("Instance method 1");
	}
	void message3() {
		System.out.println("Instace method 2");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		message();
		message1();
		StaticAndInstance obj=new StaticAndInstance();
		obj.message2();
		obj.message3();
		

	}

}
