package org.tnsif.cg.c2tc.javabasics;

import java.util.LinkedHashMap;
import java.util.Map;

public class CharFrequency {
    public static void main(String[] args) {
        String s = "AaBbA";
        Map<Character, Integer> freq = new LinkedHashMap<>();
        for (char c : s.toCharArray()) {
            freq.merge(c, 1, Integer::sum);
        }
        System.out.println(freq); // {A=2, a=1, B=1, b=1}
    }
}


