package MultiThreading;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class Multi15 {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		// TODO Auto-generated method stub
		
		ScheduledExecutorService ex=Executors.newScheduledThreadPool(2);
		
		ScheduledFuture<String> f=ex.schedule(()->{
			return "happy new year";
		}, 10, TimeUnit.SECONDS);
		
		System.out.println(f.get());
		
		ScheduledFuture<?> f2=ex.scheduleAtFixedRate(()->{
			System.out.println("welcome to the jungle");
		}, 10, 5, TimeUnit.SECONDS);
		
		System.out.println(f2.get());
		
		ex.shutdown();

	}
}
