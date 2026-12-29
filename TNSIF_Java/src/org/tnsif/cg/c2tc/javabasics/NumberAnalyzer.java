package org.tnsif.cg.c2tc.javabasics;

import java.util.Scanner;

public class NumberAnalyzer {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer N: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Please enter a number greater than 0.");
            scanner.close();
            return;
        }

        int evenCount = 0;
        int oddCount = 0;
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;
            if (i % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        double average = (double) sum / n;

        System.out.println("\n--- Summary from 1 to " + n + " ---");
        System.out.println("Total Sum   : " + sum);
        System.out.println("Average     : " + average);
        System.out.println("Even Count  : " + evenCount);
        System.out.println("Odd Count   : " + oddCount);

        scanner.close();
    }
}