class right
{
    int item;
    boolean available=false;

 synchronized void produce(int x) throws Exception
 {
     while(available)
     {
         wait();
     }
     item=x;
     available=true;
     System.out.println("Produced"+ item);
     notify();
 }
 synchronized void consumed() throws Exception
 {
     while(!available)
     {
         wait();
     }
     System.out.println("Consumed"+ item);
     available=false;
     notify();
 }
}
public class P {
    public static void main(String[] args) {
        right b=new right();

        Thread produce=new Thread(()->{
           try{
               for(int i=1; i<=5; i++)
               {
                   b.produce(i);
               }
           }
           catch (Exception e)
           {
               System.out.println(e);
           }
        });
        Thread consume=new Thread(()->{
            try{
                for(int i=1; i<=5; i++)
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
