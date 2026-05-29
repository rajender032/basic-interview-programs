package com.learn;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class AverageAgeExample {
	public static class Person {
		private int age;
		private String name;

		public Person(int age, String name) {
			super();
			this.age = age;
			this.name = name;
		}

		public int getAge() {
			return age;
		}

		public void setAge(int age) {
			this.age = age;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

	}

	public static void main(String[] args) {

		List<Person> listPerson = Arrays.asList(
				new Person(25, "Alice"), 
				new Person(30, "Bob"),
				new Person(28, "Charlie"), 
				new Person(35, "David"));
		// Calculate the average age of a list of person object
		double avgAge = listPerson.stream()
				.mapToInt(Person::getAge)
				.average().orElse(0.0);
		System.out.println(avgAge);
	}

}
