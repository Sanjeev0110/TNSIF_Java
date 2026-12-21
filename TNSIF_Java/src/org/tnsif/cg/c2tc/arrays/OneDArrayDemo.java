package org.tnsif.cg.c2tc.arrays;

public class OneDArrayDemo {

	public static void main(String[] args) {

		// 1. declare + create + assign one by one
		int[] marks = new int[3];
		marks[0] = 70;
		marks[1] = 85;
		marks[2] = 90;

		// 2. declare + initialize in one line
		int[] ages = { 20, 25, 30, 35 };

		System.out.println("Length of ages: " + ages.length);

		for (int i = 0; i < marks.length; i++) {
			System.out.println("marks[" + i + "] = " + marks[i]);
		}

		// for-each loop (read only, no index)
		int sum = 0;
		for (int a : ages) {
			sum = sum + a;
		}
		System.out.println("Sum of ages: " + sum);

		// default value for int is 0
		int[] empty = new int[2];
		System.out.println("Default value: " + empty[0]);
	}
}