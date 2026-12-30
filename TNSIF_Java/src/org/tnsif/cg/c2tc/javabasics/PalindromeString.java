package org.tnsif.cg.c2tc.javabasics;

public class PalindromeString {
    public static void main(String[] args) {
        String s = "A man, a plan, a canal: Panama";
        String t = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        boolean palindrome = true;
        for (int i = 0, j = t.length() - 1; i < j; i++, j--) {
            if (t.charAt(i) != t.charAt(j)) {
                palindrome = false;
                break;
            }
        }
        System.out.println(palindrome); // true
    }
}

