package fundamentals;

public class Student {
	String name;
	int rollno;
	String batch;
	String mobile;
    String collegename;
    static void Details() {
    	Student s1=new Student();
    	s1.name="Adyasri";
    	s1.rollno=101;
    	s1.batch="Java Full Stack";
    	s1.mobile="9640064001";
    	s1.collegename="MLRITM";
    	
    	Student s2=new Student();
    	s2.name="ankitha";
    	s2.rollno=102;
    	s2.batch="Java Full Stack";
    	s2.mobile="9274764653";
    	s2.collegename="MRITM";
    	
    	s1.detailsprint();
    	s2.detailsprint();
    }
    void detailsprint() {
    	System.out.println(name);
    	System.out.println(rollno);
    	System.out.println(batch);
    	System.out.println(mobile);
    	System.out.println(collegename);
    	System.out.println(" ");
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Details();
	}

}
