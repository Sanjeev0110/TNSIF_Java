package org.tnsif.cg.c2tc.markerinterface;

public class Student implements Registration
{
    private int id;
    private String name;
    private double fees;
    private String course;
    
    public Student(int id,String name,double fees,String course)
    {
    	this.id=id;
    	this.name=name;
    	this.fees=fees;
    	this.course=course;
    }
}