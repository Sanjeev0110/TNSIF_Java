package org.tnsif.cg.c2tc.javabasics;

public class PalindromeNumber {
    public static void main(String[] args) {
        int num = 121;
        long rev = 0; // long avoids overflow
        for (int n = num; n > 0; n /= 10) {
            rev = rev * 10 + n % 10;
        }
        // negative numbers are not palindromes
        System.out.println(num >= 0 && rev == num); // true
    }
}

