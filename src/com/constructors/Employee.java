package com.constructors;

public class Employee {
	String EmployeeName;
	double Salary;
	String CompanyName;
	{
		System.out.println("Good Morning!!");
	}
Employee(String EmployeeName,double Salary,String CompanyName){
	System.out.println("3 Arguments Called");
		this.EmployeeName=EmployeeName;
		this.Salary=Salary;
		this.CompanyName=CompanyName;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main method Started");
		Employee e1=new Employee("Adyasri",100000.00,"Infosys");
		e1.EmpInfo();
		Employee e2=new Employee("Ankitha",740000.00,"Accenture");
		e2.EmpInfo();
		System.out.println("Main method Ended");
	}
	void EmpInfo() {
		System.out.println("Employee Name:"+EmployeeName);
		System.out.println("Salary:"+Salary);
		System.out.println("Company Name:"+CompanyName);
		System.out.println("************");
		
	}

}
