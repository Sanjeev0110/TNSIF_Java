package org.tnsif.cg.c2tc.multithreads;

public class ThreadCreationDemo {

	// Way 1: extend the Thread class
	static class MyThread extends Thread {
		@Override
		public void run() {
			System.out.println("Way 1 (extends Thread) running in: " + getName());
		}
	}

	// Way 2: implement the Runnable interface (preferred)
	static class MyTask implements Runnable {
		@Override
		public void run() {
			System.out.println("Way 2 (implements Runnable) running in: " + Thread.currentThread().getName());
		}
	}

	public static void main(String[] args) throws InterruptedException {

		System.out.println("main thread is: " + Thread.currentThread().getName());

		Thread t1 = new MyThread();
		t1.setName("Worker-1");
		t1.start();       // start() creates a NEW thread and calls run() in it
		t1.join();        // wait until t1 finishes

		Thread t2 = new Thread(new MyTask(), "Worker-2");
		t2.start();
		t2.join();

		// Way 3: lambda (Runnable has one method, so a lambda fits)
		Thread t3 = new Thread(() -> System.out.println("Way 3 (lambda) running in: "
				+ Thread.currentThread().getName()), "Worker-3");
		t3.start();
		t3.join();

		// start() vs run()
		Thread t4 = new Thread(() -> System.out.println("run() called directly runs in: "
				+ Thread.currentThread().getName()));
		t4.run();         // NOT a new thread: this is an ordinary method call on main

		// Many threads at once: the order between them is not guaranteed
		Thread a = new Thread(() -> System.out.println("A done"));
		Thread b = new Thread(() -> System.out.println("B done"));
		a.start();
		b.start();
		a.join();
		b.join();
		System.out.println("main finished after A and B");
	}
}