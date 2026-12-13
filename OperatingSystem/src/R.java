class L{
    int reader=0;
    boolean writing=false;

  synchronized void read() throws Exception
  {
      while(writing)
      {
          wait();
      }
      reader++;
      System.out.println("Reading...");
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
      writing =true;
      System.out.println("Writing...");
      Thread.sleep(500);
      writing=false;
      notifyAll();
  }
}
public class R {
    public static void main(String[] args) {
      L b=new L();
      Thread r1=new Thread(()->{
         try{
             b.read();
         }
         catch (Exception e)
         {
             System.out.println(e);
         }
      });
        Thread r2=new Thread(()->{
            try{
                b.read();
            }
            catch (Exception e)
            {
                System.out.println(e);
            }
        });
        Thread w=new Thread(()->{
            try{
                b.write();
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
