package com.constructors;

public class Employe {
	int EmployeeId;
	String EmployeeName;
	double Salary;
	static int counter=1000;
	Employe(String EmployeeName,double Salary){
		System.out.println("Parameterized constructor");
		this.EmployeeId=++counter;
		this.EmployeeName=EmployeeName;
		this.Salary=Salary;
	}
	Employe(Employe e){
		this.EmployeeId=++counter;
		this.EmployeeName=e.EmployeeName;
		this.Salary=e.Salary;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main method Started");
		Employe e1=new Employe("Adyasri",5000000);
		e1.EmpInfo();
		Employe e2=new Employe(e1);
		e2.EmpInfo();

	}
	void EmpInfo() {
		System.out.println("Employee Id:"+EmployeeId);
		System.out.println("Employee Name:"+EmployeeName);
		System.out.println("Salary of Employee:"+Salary);
		System.out.println("****************");
	}

}
