package org.tnsif.cg.c2tc.statickeyworddemonstration;

// College Admission
class Student
{
	static String collegeName = "TNSIF";     // static: one copy shared by all students
	static int totalStudent = 0;             // static: counts every student created
	String name;                             // instance: each student has their own name

	Student(String name)
	{
		this.name = name;
		totalStudent++;                      // runs once per object, so it counts admissions
	}

	void show()
	{
		System.out.println("Name: " + name + " | College: " + collegeName);
	}
}

public class StaticOnVariable {

	public static void main(String[] args) {

		Student student1 = new Student("Ravi");
		Student student2 = new Student("Meena");

		student1.show();
		student2.show();

		System.out.println("Total Students: " + Student.totalStudent);   // class name, no object needed
	}

}