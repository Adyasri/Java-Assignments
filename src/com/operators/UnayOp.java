package com.operators;

public class UnayOp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     int a=15;
     int b=36;
     int c=38;
     int d=a++ + ++b*c-- - --a + ++b * ++c - a-- + --b * c++;
     System.out.println(d);
	}

}
