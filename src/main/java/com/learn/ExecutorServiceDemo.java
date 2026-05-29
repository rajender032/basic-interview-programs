package com.learn;

import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorServiceDemo {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		// TODO Auto-generated method stub
		ExecutorService executor = Executors.newSingleThreadExecutor();
		
		Callable<Integer> task = ()->{
		System.out.println("Task started ");
		return 40;	
		};
		
		Callable<Integer> task2 = ()->{
			System.out.println("Task 2 started ");
			Thread.sleep(1000);
			return 50;	
			};

		Future<Integer> future = executor.submit(task);
		Future<Integer> future1 = executor.submit(task2);
		System.out.println(future.get());
		
		CompletableFuture<Integer> cfuture = CompletableFuture.supplyAsync(null);
		CompletableFuture<Integer> cfuture2 = CompletableFuture.supplyAsync(null);
		
		
		cfuture.thenCombine(cfuture2, null);
	}

}
