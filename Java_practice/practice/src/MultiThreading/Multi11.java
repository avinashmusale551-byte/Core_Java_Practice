package MultiThreading;

import java.util.concurrent.Callable;

public class Multi11 {

	public static void main(String[] args) throws Exception{
		// TODO Auto-generated method stub
		
		
		/**
		 * 1.it is the type safe interface which return specified return type.
		 * 2.it has one 
		 * 3.difference between runnable and callable.
		 */
		Callable<String> cx=()->{
			return "hello";
		};
		System.out.println(cx.call());
		

	}
}
