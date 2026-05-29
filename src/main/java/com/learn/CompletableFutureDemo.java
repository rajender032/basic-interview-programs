package com.learn;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CompletableFutureDemo {

	public static void main(String[] args) throws InterruptedException, ExecutionException {

		CompletableFuture<String> future1  
		  = CompletableFuture.supplyAsync(() -> "Hello");
		CompletableFuture<String> future2  
		  = CompletableFuture.supplyAsync(() -> "Beautiful");
		CompletableFuture<String> future3  
		  = CompletableFuture.supplyAsync(() -> "World");

		CompletableFuture<Void> combinedFuture 
		  = CompletableFuture.allOf(future1, future2, future3);
		
		combinedFuture.get();
		String combined = Stream.of(future1, future2, future3)
				  .map(CompletableFuture::join)
				  .collect(Collectors.joining(" "));

		System.out.println("Hello Beautiful World: "+combinedFuture.get());
		
		//
		CompletableFuture<String> future = CompletableFuture.supplyAsync(() ->{
			System.out.println("");
			return "Return the Value of SupplyAsync";
		}).exceptionally(ex->{
			// Exception handling logic
			return "Default value";
		});
		
		CompletableFutureDemo d= new CompletableFutureDemo();
		CompletableFuture<Void> userrespon = CompletableFuture.runAsync(() -> d.userDetails());
		
		System.out.println("Future  : "+userrespon.get());
		future.thenApply(
				// Transform the result
				result -> result.toUpperCase()).thenAccept(
						// Consume the transformed result
						transformedResult -> System.out.println(" Result : " + transformedResult));
		
		
		CompletableFuture<Void> runfuture = CompletableFuture.runAsync(() ->{
			System.out.println("RunAsyncy in method");
		});
		
		runfuture.thenRun(() -> {
			 // Execute another task after the completion of runAsync()
			System.out.println("====================");
		});
	}

	public String userDetails() {
		System.out.println("@@@@@@@@@@");
		return "UserResponse";
	}
}
