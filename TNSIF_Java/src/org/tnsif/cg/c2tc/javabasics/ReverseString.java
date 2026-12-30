package org.tnsif.cg.c2tc.javabasics;

public class ReverseString {
    public static void main(String[] args) {
        String s = "Hello";
        char[] c = s.toCharArray();
        for (int i = 0, j = c.length - 1; i < j; i++, j--) {
            char t = c[i];
            c[i] = c[j];
            c[j] = t;
        }
        System.out.println(new String(c)); // olleH
    }
}

