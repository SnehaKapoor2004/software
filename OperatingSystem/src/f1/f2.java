package f1;
class share
{
    int reader=0;
    boolean writing=false;

 synchronized void read() throws Exception
 {
      while(writing)
      {
          wait();
      }
      reader++;
     System.out.println("reading");
     Thread.sleep(500);
     reader--;

     if(reader==0)
     {
         notifyAll();
     }
 }
 synchronized void write() throws Exception
 {
     while(writing || reader>0)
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

public class f2 {
    public static void main(String[] args) {
        share data = new share();
        Thread r1=new Thread(()->{
           try
           {
               data.read();
           }
           catch (Exception e)
           {
               System.out.println(e);
           }
        });
        Thread r2=new Thread(()->{
            try
            {
                data.read();
            }
            catch (Exception e)
            {
                System.out.println(e);
            }
        });
        Thread w1=new Thread(()->{
            try
            {
                data.write();
            }
            catch (Exception e)
            {
                System.out.println(e);
            }
        });
        r1.start();
        r2.start();
        w1.start();
    }
}
