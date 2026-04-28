package com.myjavaproject;

public class TestDemo1 {
	
	

	public static void main(String[] args) {
		System.out.println("main method started");
		System.out.println("main method ended");
		
		

	}
	static {
		System.out.println("static is loaded");
		TestDemo1 t=new TestDemo1();
		
	}
	{
		System.out.println("instance is loaded");
		
	}
	

}
