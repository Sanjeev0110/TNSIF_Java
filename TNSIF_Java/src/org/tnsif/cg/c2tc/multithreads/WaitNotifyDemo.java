package org.tnsif.cg.c2tc.multithreads;

public class WaitNotifyDemo {

	// A shared box that holds ONE item. Producer puts, consumer takes.
	static class Box {
		private int item;
		private boolean full = false;

		synchronized void put(int value) throws InterruptedException {
			while (full) {
				wait();            // box is full: wait until the consumer takes the item
			}
			item = value;
			full = true;
			System.out.println("Produced " + value);
			notify();              // wake the consumer
		}

		synchronized int take() throws InterruptedException {
			while (!full) {
				wait();            // box is empty: wait until the producer puts an item
			}
			full = false;
			System.out.println("Consumed " + item);
			notify();              // wake the producer
			return item;
		}
	}

	public static void main(String[] args) throws InterruptedException {

		Box box = new Box();

		Thread producer = new Thread(() -> {
			try {
				for (int i = 1; i <= 5; i++) {
					box.put(i);
				}
			} catch (InterruptedException e) { }
		});

		Thread consumer = new Thread(() -> {
			try {
				for (int i = 1; i <= 5; i++) {
					box.take();
				}
			} catch (InterruptedException e) { }
		});

		producer.start();
		consumer.start();
		producer.join();
		consumer.join();
		System.out.println("Done");
	}
}