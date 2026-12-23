package com.constructors;

public class Employe {
	static int EmployeeId = 0;;
	String EmployeeName;
	double Salary;
	{
		EmployeeId++;
	}

	Employe() {
		

	}

	Employe(String EmployeeName, double Salary) {
		System.out.println("Parameterized constructor");

		this.EmployeeName = EmployeeName;
		this.Salary = Salary;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Main method Started");
		Employe e1 = new Employe("Adyasri", 5000000);
		e1.EmpInfo();
		Employe e2 = new Employe("abc",76865);
		e2.EmpInfo();
		Employe e3 = new Employe("abc",76865);
		e3.EmpInfo();

	}

	void EmpInfo() {
		System.out.println("Employee Id:" + EmployeeId);
		System.out.println("Employee Name:" + EmployeeName);
		System.out.println("Salary of Employee:" + Salary);
		System.out.println("****************");
	}

}
