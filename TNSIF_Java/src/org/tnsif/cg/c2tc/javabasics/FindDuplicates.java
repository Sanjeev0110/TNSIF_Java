package org.tnsif.cg.c2tc.javabasics;

import java.util.Scanner;

public class FindDuplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Duplicates:");
        for (int i = 0; i < n; i++) {
            int before = 0;
            for (int j = 0; j < i; j++) {
                if (arr[j] == arr[i]) {
                    before++;
                }
            }
            if (before == 1) { // second time seen, so print only once
                System.out.println(arr[i]);
            }
        }
    }
}