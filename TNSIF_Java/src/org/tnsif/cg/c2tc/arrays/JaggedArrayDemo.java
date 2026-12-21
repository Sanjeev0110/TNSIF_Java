package org.tnsif.cg.c2tc.arrays;

public class JaggedArrayDemo {

	public static void main(String[] args) {

		// each row has a different length
		int[][] jag = new int[3][];
		jag[0] = new int[] { 1 };
		jag[1] = new int[] { 2, 3 };
		jag[2] = new int[] { 4, 5, 6 };

		for (int i = 0; i < jag.length; i++) {
			for (int j = 0; j < jag[i].length; j++) {
				System.out.print(jag[i][j] + " ");
			}
			System.out.println();
		}
	}
}