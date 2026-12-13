package f1;

import java.util.LinkedList;
import java.util.Queue;

class b
{
    private Queue<Integer>q=new LinkedList<>();
    private int capacity=3;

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
    synchronized void consume() throws Exception {
        while (q.isEmpty()) {
            wait();
        }
        int item = q.remove();
        System.out.println("consumed" + item);
        System.out.println("Buffer" + q);
        notifyAll();
    }
}
public class f3 {
    public static void main(String[] args) {
         b share = new b();
         Thread produce=new Thread(()->
         {
            try
            {
                for(int i=1; i<=5; i++)
                {
                    share.produce(i);
                }
            }
            catch(Exception e)
            {
                System.out.println(e);
            }
         });
         Thread consume=new Thread(()->{
            try
            {
                for(int i=1; i<=5; i++)
                {
                    share.consume();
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
