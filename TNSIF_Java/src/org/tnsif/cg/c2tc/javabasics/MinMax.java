package org.tnsif.cg.c2tc.javabasics;

public class MinMax {
    public static void main(String[] args) {
        int[] arr = {10, 5, 20, 8};
        int min = arr[0], max = arr[0]; // array must not be empty
        for (int x : arr) {
            min = Math.min(min, x);
            max = Math.max(max, x);
        }
        System.out.println("Largest: " + max + ", Smallest: " + min); // Largest: 20, Smallest: 5
    }
}