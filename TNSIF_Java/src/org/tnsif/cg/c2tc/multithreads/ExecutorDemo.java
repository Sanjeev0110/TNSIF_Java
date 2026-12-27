package org.tnsif.cg.c2tc.multithreads;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorDemo {

	public static void main(String[] args) throws InterruptedException, ExecutionException {

		ExecutorService pool = Executors.newFixedThreadPool(2);

		List<Future<Integer>> results = new ArrayList<>();
		for (int i = 1; i <= 5; i++) {
			final int n = i;
			Callable<Integer> task = () -> n * n;
			results.add(pool.submit(task));
		}

		for (Future<Integer> f : results) {
			System.out.println("Result: " + f.get());
		}

		pool.shutdown();
		System.out.println("Pool shut down: " + pool.isShutdown());
	}
}