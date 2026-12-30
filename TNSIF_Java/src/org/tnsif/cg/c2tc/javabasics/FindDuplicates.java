package org.tnsif.cg.c2tc.javabasics;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class FindDuplicates {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 1, 2};
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = new LinkedHashSet<>();
        for (int x : arr) {
            if (!seen.add(x)) {
                duplicates.add(x);
            }
        }
        System.out.println(duplicates); // [2, 1]
    }
}

