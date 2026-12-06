package MultiThreading;

public class Multi5 {

   public static void main(String[] args) throws InterruptedException {
   
       
       Counter counter=new Counter();
       
       Thread1 t1=new Thread1();
       
       Thread2 t2=new Thread2();
       
       t1.count=counter;
       t2.count=counter;
       
       t1.start();
       
       t2.start();
       
       
       t1.join();
       t2.join();
       
       System.out.println(counter.getCounter());
   }
}


class Counter
{
   int counter=0;
 
   public synchronized void increase()
   {
       this.counter++;
   }
   
   public int getCounter()
   {
       return this.counter;
   }
}

class Thread1 extends Thread
{
   Counter count;
   
   public void run()
   {
       for(int i=1;i<=100000;i++)
       {
       count.increase();
       }
   }
}

class Thread2 extends Thread
{
   Counter count;
   public void run()
   {
       for(int i=1;i<=100000;i++)
       {
       count.increase();
       }
   }
}