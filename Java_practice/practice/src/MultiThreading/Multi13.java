package MultiThreading;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class Multi13 {

	public static void main(String[] args) throws InterruptedException, ExecutionException, TimeoutException {
		// TODO Auto-generated method stub

		
		Callable<Integer> c1=()->{
			return 10+20;
		};
		Callable<Integer> c2=()->{
			return 100+52;
		};
		
		ExecutorService ex=Executors.newFixedThreadPool(2);
		
		Future<Integer> f1=ex.submit(c1);
		Future<Integer> f2=ex.submit(c2);
		
		System.out.println(f1.get(15, TimeUnit.SECONDS));
		System.out.println(f2.get(5, TimeUnit.SECONDS));
		
		
	}
}
