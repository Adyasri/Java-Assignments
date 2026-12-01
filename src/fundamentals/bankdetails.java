package fundamentals;

public class bankdetails {
    static int Accountnumber=1001;
	String holdername;
	long mobileno;
	String IFSCcode;
	double balance;
	
	void printdetails() {
		System.out.println(Accountnumber);
		System.out.println( holdername);
		System.out.println( mobileno);
		System.out.println(IFSCcode);
		System.out.println(balance);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		details();

	}
	static void details() {
		bankdetails b1=new bankdetails();
		b1.Accountnumber= Accountnumber++;
		b1.holdername="adyasri";
		b1.mobileno=9640001000L;
		b1.IFSCcode="SBI63563";
		b1.balance=7843626352d;
		b1.printdetails();
		bankdetails b2=new bankdetails();
		b2.Accountnumber= Accountnumber+1;
		b2.holdername="ankitha";
		b2.mobileno=8340001000L;
		b2.IFSCcode="SBI736563";
		b2.balance=784635354352d;
		b2.printdetails();
		
		
	}

}
