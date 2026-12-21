package org.tnsif.cg.c2tc.collections;

import java.util.Vector;

public class VectorDemo {

	public static void main(String[] args) throws InterruptedException {
		Vector<String> users=new Vector<>();
		users.add("Ravi");
		users.add("Priya");
		users.add("Kumar");
		
		Thread t1=new Thread(()-> {
			System.out.println("Thread 1 reading: "+users.get(0));
		});
		
		Thread t2=new Thread(()->{
			users.set(1, "Anitha");
			System.out.println("Thread 2 Updated User");
		});

		Thread t3=new Thread(()-> {
			System.out.println("Thread 3 checking :"+users.contains("Kumar"));
			
		});
		
		t1.start();
		t2.start();
		t3.start();
		
		t1.join();
		t2.join();
		t3.join();
		
		System.out.println("Final users :"+users);
	}

}