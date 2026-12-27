package org.tnsif.cg.c2tc.strings;

public class StringBuilderDemo {

	// Reverse a String
	static String reverse(String s) {
		return new StringBuilder(s).reverse().toString();
	}

	// Palindrome: reads the same forward and backward
	static boolean isPalindrome(String s) {
		return s.equalsIgnoreCase(reverse(s));
	}

	// Count vowels
	static int countVowels(String s) {
		int count = 0;
		for (char c : s.toLowerCase().toCharArray()) {
			if ("aeiou".indexOf(c) != -1) {
				count++;
			}
		}
		return count;
	}

	public static void main(String[] args) {

		// StringBuilder is MUTABLE: the same object is changed
		StringBuilder sb = new StringBuilder("Java");
		sb.append(" Programming");      // add at the end
		sb.insert(0, "Learn ");         // add at a position
		sb.replace(6, 10, "JAVA");      // replace characters 6 to 9
		System.out.println(sb);
		sb.delete(0, 6);                // remove characters 0 to 5
		System.out.println(sb);
		sb.reverse();
		System.out.println(sb);
		System.out.println("length: " + sb.length());

		// StringBuffer has the same methods but is thread-safe (and slower)
		StringBuffer buf = new StringBuffer("Safe");
		buf.append(" copy");
		System.out.println(buf);

		// Why StringBuilder: String + inside a loop creates a new object every time
		StringBuilder numbers = new StringBuilder();
		for (int i = 1; i <= 5; i++) {
			numbers.append(i).append(' ');
		}
		System.out.println(numbers.toString().trim());

		// Small programs
		System.out.println("reverse(\"hello\")       : " + reverse("hello"));
		System.out.println("isPalindrome(\"Madam\")  : " + isPalindrome("Madam"));
		System.out.println("isPalindrome(\"Java\")   : " + isPalindrome("Java"));
		System.out.println("countVowels(\"Education\"): " + countVowels("Education"));
	}
}