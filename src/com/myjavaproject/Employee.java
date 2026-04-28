package com.myjavaproject;

public class Employee {

	public static void main(String[] args) {
		int eid=111;
		String ename="unknown";
		
		
		static int orgID=555;
		static String orgName="Vcube";
		
		
		Employee emp1=new Employee();
		emp1.eid=101;
		emp1.ename="sri";
		
		System.out.println("organization ID:"+orgID);
		System.out.println("organization Name:"+orgName);
		System.out.println("Employee ID:"+emp1.eid);
		System.out.println("Employee Name:"+emp1.ename);
		
		

	}

}
