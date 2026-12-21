package org.tnsif.cg.c2tc.collections;

import java.util.Stack;

public class StackDemo {

	public static void main(String[] args) {
		Stack<String> stackobj=new Stack<>();
		stackobj.push("Type A");
		stackobj.push("Type B");
		stackobj.push("Delete C");
		System.out.println("Stack :"+stackobj);
		System.out.println("Peek :"+stackobj.peek());
		System.out.println("Remove the element :"+stackobj.pop());
		System.out.println("Remove the element :"+stackobj.pop());
		System.out.println("Remaining :"+stackobj);
		System.out.println("Is stack Empty :"+stackobj.isEmpty());
		

	}

}