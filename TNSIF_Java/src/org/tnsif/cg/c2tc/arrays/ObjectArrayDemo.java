package org.tnsif.cg.c2tc.arrays;

public class ObjectArrayDemo {

	static class Student {
		int id;
		String name;

		Student(int id, String name) {
			this.id = id;
			this.name = name;
		}
	}

	public static void main(String[] args) {

		String[] cities = { "Chennai", "Pune", "Delhi" };
		for (String c : cities) {
			System.out.println(c);
		}

		// other types
		double[] prices = { 10.5, 20.75 };
		char[] grades = { 'A', 'B', 'C' };
		boolean[] flags = new boolean[2]; // default false
		System.out.println(prices[1] + " " + grades[0] + " " + flags[0]);

		// array of objects
		Student[] students = new Student[2];
		students[0] = new Student(1, "Asha");
		students[1] = new Student(2, "Ravi");
		for (Student s : students) {
			System.out.println(s.id + " " + s.name);
		}
	}
}