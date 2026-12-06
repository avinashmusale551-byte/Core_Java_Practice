package MultiThreading;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class Multi12 {

	public static void main(String[] args) throws InterruptedException, ExecutionException, TimeoutException {
		// TODO Auto-generated method stub
		
		Callable<String> ca=()->{
			return "pune";
		};
	
		ExecutorService ex=Executors.newSingleThreadExecutor();
		Future<String> f=ex.submit(ca);
		System.out.println(f.get(6, TimeUnit.SECONDS));

	}
}
