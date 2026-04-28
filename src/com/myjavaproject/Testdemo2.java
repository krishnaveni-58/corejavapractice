package com.myjavaproject;

public class Testdemo2 {
	static {
		System.out.println("static is loaded");
		TestDemo1 t=new TestDemo1();
		
	}
	{
		System.out.println("instance is loaded");
		
	}


	public static void main(String[] args) {
	System.out.println("main method started");

	}

}
