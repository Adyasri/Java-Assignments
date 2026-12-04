package fundamentals;

public class GarbageCollection {
	GarbageCollection ref;
	protected void finalize() throws Throwable {
		System.out.println("finalize method");
	}
	void nullify() {
		GarbageCollection g1=new GarbageCollection();
		g1=null;
		System.out.println("Nullifying method");
	}
	void reassigning() {
		GarbageCollection g2=new GarbageCollection();
		GarbageCollection g3=new GarbageCollection();
		g2=g3;
		System.out.println("Reassigning method");
	}
	void Anonymous() {
		new GarbageCollection();
		System.out.println("Anonymous method");
	}
	void OutOfScope() {
		GarbageCollection g4=new GarbageCollection();
		System.out.println("OutOfScope");
	}
    void IcelandOfIsolation() {
    	GarbageCollection g5=new GarbageCollection();
    	GarbageCollection g6=new GarbageCollection();
    	g5.ref =g6;
    	g6.ref =g5;
    	g5=null;
    	g6=null;
    	System.out.println("Island Of Isolation");
    	
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main method started");
		GarbageCollection gc=new GarbageCollection();
		gc.nullify();
		gc.reassigning();
		gc.Anonymous();
		gc.OutOfScope();
		gc.IcelandOfIsolation();
		System.gc();
		System.out.println("Main method ended");

	}

}
