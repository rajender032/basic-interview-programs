package com.learn;

@FunctionalInterface
public interface FuncationalInterfaceExample {
  
	void method2();
	
	public default void method() {
		System.out.println("Default method in Interface");
	}
	
	public static void method1() {
		System.out.println("Static method in Inteface");
	}
}
