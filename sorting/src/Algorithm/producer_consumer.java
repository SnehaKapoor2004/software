package Algorithm;

import java.util.PriorityQueue;

public class producer_consumer {
  PriorityQueue<Integer>q=new PriorityQueue<>();
  int capacity=5;
  synchronized void produce(int item) throws Exception
  {
      while(q.size()==capacity)
      {
          wait();
      }
      q.add(item);
      System.out.println("produce" + item);
      System.out.println("buffer" + q);
      notifyAll();
  }
  synchronized void consumed() throws Exception
  {
      while(q.isEmpty())
      {
          wait();
      }
      int item=q.remove();
      System.out.println("consumed" + item);
      System.out.println("Buffer" + q);
      notifyAll();
  }
    public static void main(String[] args) {
        producer_consumer b =new producer_consumer();
        Thread produce = new Thread(()->{
           try
           {
               for(int i=0; i<5; i++)
               {
                   b.produce(i);
               }
           }
           catch (Exception e)
           {
               System.out.println(e);
           }
        });
        Thread consume = new Thread(()->{
           try
           {
               for(int i=0; i<5; i++)
               {
                   b.consumed();
               }
           }
           catch (Exception e)
           {
               System.out.println(e);
           }
        });
        produce.start();
        consume.start();
    }
}
