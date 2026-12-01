package fundamentals;

public class Garbagecoll {
	static void method1() {
		Garbagecoll obj1=new Garbagecoll();
		obj1=null;
		System.out.println("nullify ");
	}
	static void method2() {
		Garbagecoll obj2=new Garbagecoll();
		Garbagecoll obj3=new Garbagecoll();
		obj2=obj3;
		System.out.println("reference method");
		
	}
	static void method3() {
		Garbagecoll obj4=new Garbagecoll();
		System.out.println("out of scope");
	}
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method called");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	     method1();
	     method2();
	     method3();
		System.gc();
		System.out.println("ended");


	}

}
