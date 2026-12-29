package org.tnsif.cg.c2tc.javabasics;

import java.util.LinkedHashMap;
import java.util.Map;

public class CharFrequencyIgnoreCase {
    public static void main(String[] args) {
        String s = "AaBbA";
        Map<Character, Integer> freq = new LinkedHashMap<>();
        for (char c : s.toCharArray()) {
            freq.merge(Character.toLowerCase(c), 1, Integer::sum);
        }
        System.out.println(freq); // {a=3, b=2}
    }
}