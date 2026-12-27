package org.tnsif.cg.c2tc.multithreads;

public class ThreadMethodsDemo {

	public static void main(String[] args) throws InterruptedException {

		// Thread life cycle: NEW -> RUNNABLE -> (TIMED_WAITING / WAITING / BLOCKED) -> TERMINATED
		Thread t = new Thread(() -> {
			try {
				Thread.sleep(500);  // sleep: pause this thread for 500 ms
			} catch (InterruptedException e) {
				System.out.println("Interrupted while sleeping");
			}
		}, "Sleeper");

		System.out.println("Before start : " + t.getState());    // NEW
		t.start();
		Thread.sleep(100);
		System.out.println("While sleeping: " + t.getState());   // TIMED_WAITING
		System.out.println("isAlive       : " + t.isAlive());    // true
		t.join();                                                  // main waits for t to end
		System.out.println("After join    : " + t.getState());   // TERMINATED
		System.out.println("isAlive       : " + t.isAlive());    // false

		// Priority (1 to 10, default 5): only a hint to the scheduler, no guarantee
		Thread p = new Thread(() -> { });
		System.out.println("Default priority: " + p.getPriority());
		p.setPriority(Thread.MAX_PRIORITY);
		System.out.println("New priority    : " + p.getPriority());

		// interrupt(): ask a sleeping/waiting thread to stop
		Thread sleeper = new Thread(() -> {
			try {
				Thread.sleep(10000);
			} catch (InterruptedException e) {
				System.out.println("Sleeper was interrupted, stopping early");
			}
		});
		sleeper.start();
		sleeper.interrupt();
		sleeper.join();

		// Daemon thread: a background helper. The JVM exits when only daemon threads remain.
		Thread d = new Thread(() -> {
			while (true) {
				try { Thread.sleep(100); } catch (InterruptedException e) { }
			}
		});
		d.setDaemon(true);   // must be set BEFORE start()
		d.start();
		System.out.println("Daemon thread? " + d.isDaemon());
		System.out.println("main ends; the daemon does not keep the JVM alive");
	}
}