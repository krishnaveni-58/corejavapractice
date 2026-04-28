package com.myjavaproject;

public class Test {

	public static void main(String[] args) throws ClassNotFoundException{
		System.out.println("main method started");
		Class.forName("com.myjavaproject.Hello");
		Class.forName("java.lang.String");
		Class.forName("java.lang.String");
		System.out.println("main method ended successfully");

		
		
		}

}
