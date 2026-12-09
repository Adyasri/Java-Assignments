package com.constructors;

public class Student {
		int rollno;
		String name;
		int marks;
		Student(){
			rollno=1101;
			name="Adyasri";
			marks=50;
		}
		void display() {
			System.out.println("Roll no:"+rollno);
			System.out.println("Name:"+name);
			System.out.println("Marks:"+ marks);
		}

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			Student s=new Student();
			s.display();

		}

	}


