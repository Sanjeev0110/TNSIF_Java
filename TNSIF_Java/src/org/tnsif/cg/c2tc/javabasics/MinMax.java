package org.tnsif.cg.c2tc.javabasics;

import java.util.Scanner;

public class MinMax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Size must be at least 1");
            return;
        }

        System.out.println("Enter elements:");
        int min = sc.nextInt();
        int max = min;
        for (int i = 1; i < n; i++) {
            int x = sc.nextInt();
            if (x < min) {
                min = x;
            }
            if (x > max) {
                max = x;
            }
        }
        System.out.println("Largest: " + max);
        System.out.println("Smallest: " + min);
    }
}

