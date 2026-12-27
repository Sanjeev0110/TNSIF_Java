package org.tnsif.cg.c2tc.strings;

public class StringBasicsDemo {

	public static void main(String[] args) {

		// ---- 1. Creating Strings ----
		String s1 = "Java";              // literal: stored in the String pool
		String s2 = "Java";              // reuses the same pooled object
		String s3 = new String("Java");  // new object on the heap, outside the pool

		System.out.println("s1 == s2      : " + (s1 == s2));        // true  (same object)
		System.out.println("s1 == s3      : " + (s1 == s3));        // false (different objects)
		System.out.println("s1.equals(s3) : " + s1.equals(s3));     // true  (same content)
		System.out.println("s1 == s3.intern(): " + (s1 == s3.intern())); // true

		// ---- 2. Immutability ----
		String a = "Hello";
		a.concat(" World");              // result is thrown away, a is NOT changed
		System.out.println("After concat without assigning: " + a);
		a = a.concat(" World");          // assign the new String to the variable
		System.out.println("After assigning: " + a);

		// ---- 3. Common methods ----
		String text = "  Java Programming  ";
		String t = text.trim();
		System.out.println("trim          : [" + t + "]");
		System.out.println("length        : " + t.length());
		System.out.println("charAt(0)     : " + t.charAt(0));
		System.out.println("substring(5)  : " + t.substring(5));
		System.out.println("substring(0,4): " + t.substring(0, 4));
		System.out.println("indexOf('a')  : " + t.indexOf('a'));
		System.out.println("lastIndexOf('a'): " + t.lastIndexOf('a'));
		System.out.println("contains      : " + t.contains("Program"));
		System.out.println("startsWith    : " + t.startsWith("Java"));
		System.out.println("endsWith      : " + t.endsWith("ing"));
		System.out.println("toUpperCase   : " + t.toUpperCase());
		System.out.println("toLowerCase   : " + t.toLowerCase());
		System.out.println("replace       : " + t.replace('a', '@'));
		System.out.println("isEmpty       : " + "".isEmpty());
		System.out.println("isBlank       : " + "   ".isBlank());
		System.out.println("equalsIgnoreCase: " + "JAVA".equalsIgnoreCase("java"));

		// ---- 4. compareTo (0 = equal, negative = comes before, positive = comes after) ----
		System.out.println("apple vs banana : " + "apple".compareTo("banana"));
		System.out.println("same vs same    : " + "same".compareTo("same"));

		// ---- 5. split, join, valueOf, toCharArray ----
		String csv = "red,green,blue";
		String[] colors = csv.split(",");
		for (String c : colors) {
			System.out.print(c + " ");
		}
		System.out.println();
		System.out.println("join          : " + String.join("-", colors));
		System.out.println("valueOf(100)  : " + String.valueOf(100) + " (now a String)");
		System.out.println("parseInt(\"50\") : " + (Integer.parseInt("50") + 1));

		char[] chars = "hello".toCharArray();
		System.out.println("toCharArray length: " + chars.length);

		// ---- 6. Joining with + and format ----
		int age = 20;
		System.out.println("Age is " + age);
		System.out.println(String.format("Name: %s, Age: %d, Marks: %.2f", "Asha", 20, 85.5));
	}
}