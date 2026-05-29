package com.learn;

public class FuncationalClass implements FuncationalInterfaceExample{
	
	@Override
	public void method() {
//		method();
		System.out.println("Default method in Class");
		FuncationalInterfaceExample.super.method();
	}

	public static void main(String[] args) {
		FuncationalClass fc = new FuncationalClass();
		fc.method();
		FuncationalInterfaceExample.method1();

	}

	@Override
	public void method2() {
		// TODO Auto-generated method stub
		
	}

}
