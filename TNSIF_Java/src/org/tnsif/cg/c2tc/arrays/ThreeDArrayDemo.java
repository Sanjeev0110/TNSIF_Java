package org.tnsif.cg.c2tc.arrays;

public class ThreeDArrayDemo {

	public static void main(String[] args) {

		// 2 blocks, each with 2 rows and 3 columns
		int[][][] cube = {
				{ { 1, 2, 3 }, { 4, 5, 6 } },
				{ { 7, 8, 9 }, { 10, 11, 12 } }
		};

		System.out.println("cube[1][0][2] = " + cube[1][0][2]); // 9

		for (int i = 0; i < cube.length; i++) {
			System.out.println("Block " + i);
			for (int j = 0; j < cube[i].length; j++) {
				for (int k = 0; k < cube[i][j].length; k++) {
					System.out.print(cube[i][j][k] + " ");
				}
				System.out.println();
			}
		}
	}
}