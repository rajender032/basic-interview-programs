package com.learn.custom.annotation;

public class DemoAnnotation {

	@Loggable(message = "Processing Data")
	public void processData() {
		System.out.println("CCC");
		
	}
	
	public static void main(String[] args) {

		DemoAnnotation dm = new DemoAnnotation();
		dm.processData();
	}

}
