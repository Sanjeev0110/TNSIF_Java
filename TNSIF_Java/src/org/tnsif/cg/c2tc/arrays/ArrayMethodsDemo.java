package org.tnsif.cg.c2tc.arrays;

import java.util.Arrays;

public class ArrayMethodsDemo {

	// pass an array to a method
	static int findMax(int[] a) {
		int max = a[0];
		for (int x : a) {
			if (x > max) {
				max = x;
			}
		}
		return max;
	}

	// return an array from a method
	static int[] squares(int n) {
		int[] r = new int[n];
		for (int i = 0; i < n; i++) {
			r[i] = (i + 1) * (i + 1);
		}
		return r;
	}

	public static void main(String[] args) {

		int[] nums = { 40, 10, 30, 20 };

		System.out.println("Max: " + findMax(nums));
		System.out.println("Squares: " + Arrays.toString(squares(5)));

		Arrays.sort(nums);
		System.out.println("Sorted: " + Arrays.toString(nums));
		System.out.println("Index of 30: " + Arrays.binarySearch(nums, 30));

		int[] copy = Arrays.copyOf(nums, nums.length);
		System.out.println("Equal copy? " + Arrays.equals(nums, copy));

		int[][] m = { { 1, 2 }, { 3, 4 } };
		System.out.println(Arrays.deepToString(m));
	}
}