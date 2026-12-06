package MultiThreading;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Multi10 {

	public static void main(String[] args) {
		
		Runnable run1=()->{
			System.out.println("some task");
		};
		
		Runnable run2=()->{
			for(int i=0;i<100;i++) {
			System.out.println("some task :"+i);
			}};
		ScheduledExecutorService ex=Executors.newSingleThreadScheduledExecutor();
		
		ex.schedule(run1, 5, TimeUnit.SECONDS);
		ex.scheduleWithFixedDelay(run2, 5, 6, TimeUnit.SECONDS);
		

	}
}
