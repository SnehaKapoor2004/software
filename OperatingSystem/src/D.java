class bb{
    int read;
    boolean writing=false;

    synchronized void reader() throws Exception
    {
        while(writing)
        {
            wait();
        }
        read++;
        System.out.println("reading");
        Thread.sleep(500);
        read--;
        notifyAll();
    }
    synchronized void writing() throws Exception
    {
        while(writing || read>0)
        {
            wait();
        }
        writing=true;
        System.out.println("writing");
        Thread.sleep(500);
        writing=false;
        notifyAll();
    }
}
public class D
{
    public static void main(String[] args) {
        bb b=new bb();
        Thread r1=new Thread(()->{
           try
           {
               b.reader();
           }
           catch (Exception e)
           {
               System.out.println(e);
           }
        });
        Thread r2=new Thread(()->{
            try
            {
                for(int i=1; i<=5; i++) {
                    b.reader();
                }
            }
            catch (Exception e)
            {
                System.out.println(e);
            }
        });
        Thread w=new Thread(()->{
            try
            {
                for(int i=1; i<=5; i++) {
                    b.writing();
                }
            }
            catch (Exception e)
            {
                System.out.println(e);
            }
        });
        r1.start();
        r2.start();
        w.start();
    }
}