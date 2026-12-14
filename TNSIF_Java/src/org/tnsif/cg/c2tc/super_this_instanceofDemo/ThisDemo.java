package org.tnsif.cg.c2tc.super_this_instanceofDemo;

class Student
{
	private int id;                  // private: can't be reached directly from outside
	private String name;
	private double marks;

	// Setters: store a value (parameter has the same name as the data member)
	public void setId(int id)
	{
		this.id = id;
	}

	public void setName(String name)
	{
		this.name = name;
	}

	public void setMarks(double marks)
	{
		if (marks >= 0 && marks <= 100)
		{
			this.marks = marks;
		}
		else
		{
			System.out.println("Invalid marks: " + marks);
		}
	}

	// Getters: return the stored value
	public int getId()
	{
		return this.id;
	}

	public String getName()
	{
		return this.name;
	}

	public double getMarks()
	{
		return this.marks;
	}
}

public class ThisDemo {

	public static void main(String[] args) {

		Student s = new Student();

		s.setId(101);
		s.setName("Ravi");
		s.setMarks(85.5);

		System.out.println("ID: " + s.getId());
		System.out.println("Name: " + s.getName());
		System.out.println("Marks: " + s.getMarks());

		s.setMarks(150);             // rejected by the setter
		System.out.println("Marks after bad update: " + s.getMarks());
		
		
		System.out.println();
	}

}