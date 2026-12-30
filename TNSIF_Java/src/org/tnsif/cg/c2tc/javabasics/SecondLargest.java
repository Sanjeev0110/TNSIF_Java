package org.tnsif.cg.c2tc.javabasics;

public class SecondLargest {
    public static void main(String[] args) {
        int[] arr = {10, 5, 20, 20, 8};
        long first = Long.MIN_VALUE, second = Long.MIN_VALUE;
        for (int x : arr) {
            if (x > first) {
                second = first;
                first = x;
            } else if (x > second && x < first) {
                second = x;
            }
        }
        if (second == Long.MIN_VALUE) {
            System.out.println("No second largest element");
        } else {
            System.out.println(second); // 10
        }
    }
}


