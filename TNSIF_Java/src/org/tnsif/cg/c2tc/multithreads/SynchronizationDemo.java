package org.tnsif.cg.c2tc.multithreads;

import java.util.concurrent.atomic.AtomicInteger;

public class SynchronizationDemo {

	static class UnsafeCounter {
		int count = 0;
		void increment() { count++; }          // read, add, write: 3 steps, not atomic
	}

	static class SafeCounter {
		int count = 0;
		synchronized void increment() { count++; } // only one thread at a time
	}

	// run the same job in 2 threads: each adds 100000 times
	static void runTwice(Runnable job) throws InterruptedException {
		Thread a = new Thread(job);
		Thread b = new Thread(job);
		a.start();
		b.start();
		a.join();
		b.join();
	}

	public static void main(String[] args) throws InterruptedException {

		UnsafeCounter unsafe = new UnsafeCounter();
		runTwice(() -> { for (int i = 0; i < 100000; i++) unsafe.increment(); });
		System.out.println("Without synchronized (expected 200000): " + unsafe.count);

		SafeCounter safe = new SafeCounter();
		runTwice(() -> { for (int i = 0; i < 100000; i++) safe.increment(); });
		System.out.println("With synchronized    (expected 200000): " + safe.count);

		// Another fix: atomic classes (lock-free, good for simple counters)
		AtomicInteger atomic = new AtomicInteger();
		runTwice(() -> { for (int i = 0; i < 100000; i++) atomic.incrementAndGet(); });
		System.out.println("With AtomicInteger   (expected 200000): " + atomic.get());

		// synchronized block: lock only the small part that needs it
		Object lock = new Object();
		int[] total = { 0 };
		runTwice(() -> {
			for (int i = 0; i < 100000; i++) {
				synchronized (lock) {
					total[0]++;
				}
			}
		});
		System.out.println("With synchronized block (expected 200000): " + total[0]);
	}
}