package org.tnsif.cg.c2tc.javabasics;

import java.util.Scanner;

public class CharFrequencyIgnoreCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine().toLowerCase();

        int[] count = new int[65536];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i)]++;
        }

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (count[c] > 0) {
                System.out.println(c + " = " + count[c]);
                count[c] = 0;
            }
        }
    }
}

