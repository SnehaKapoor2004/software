import java.util.LinkedList;
import java.util.Queue;

class sharedbuffer{
    private Queue<Integer> q= new LinkedList<>();
    private int capacity = 3;

synchronized void produce(int item) throws Exception
{
    boolean f=false;
    while(q.size()==capacity)
    {
        if(f==false) {
            f=true;
            System.out.println("Producer is Waiting ");
        }
        wait();
    }
    q.add(item);
    System.out.println("Produce" + item);
    System.out.println("Buffer" + q);
    notifyAll();
}
synchronized void consume() throws Exception
{
    boolean f=false;
    while(q.isEmpty())
    {
        if(f==false) {
            f=true;
            System.out.println("Consumer is waiting ");
        }
        wait();
    }
    int item=q.remove();
    System.out.println("consumed"+ item);
    System.out.println("Buffer" + q);
    notifyAll();
}
}
public class Producer_consumer {
    public static void main(String[] args) {
        sharedbuffer b =new sharedbuffer();
        Thread produce=new Thread(()->{
            try {
                for (int i = 1; i <= 10; i++) {
                    b.produce(i);
                }
            }
            catch(Exception e)
            {
                System.out.println(e);
            }
        });
        Thread consume=new Thread(()->{
            try {
                for (int i = 1; i <= 10; i++) {
                    b.consume();
                }
            }
            catch(Exception e)
            {
                System.out.println(e);
            }
        });
        produce.start();
        consume.start();
    }
}
