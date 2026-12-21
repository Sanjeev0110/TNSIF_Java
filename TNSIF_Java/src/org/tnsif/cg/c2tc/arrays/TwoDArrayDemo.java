package org.tnsif.cg.c2tc.arrays;

public class TwoDArrayDemo {

	public static void main(String[] args) {

		int[][] matrix = {
				{ 1, 2, 3 },
				{ 4, 5, 6 },
				{ 7, 8, 9 }
		};

		System.out.println("Element at row 1, col 2: " + matrix[1][2]); // 6

		for (int i = 0; i < matrix.length; i++) {          // rows
			for (int j = 0; j < matrix[i].length; j++) {   // columns
				System.out.print(matrix[i][j] + " ");
			}
			System.out.println();
		}

		// create with size, fill later
		int[][] table = new int[2][3];
		table[0][0] = 10;
		table[1][2] = 20;
		System.out.println("table[1][2] = " + table[1][2]);
	}
}