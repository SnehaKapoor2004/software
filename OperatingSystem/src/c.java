import java.util.concurrent.Semaphore;

public class c {
    public static void main(String[] args) {
        int n=5;
        Semaphore[] fork=new Semaphore[n];
        for(int i=0; i<n; i++)
        {
            fork[i]=new Semaphore(1);
        }
        for(int i=0; i<n; i++)
        {
            int p=i;

            int left=p;
            int right=(p+1)%n;
            int firstfork=Math.min(left, right);
            int secondfork=Math.max(left, right);

            Thread t=new Thread(()->{
               try{
                   System.out.println("philospher" + p + "is hungry");
                   fork[firstfork].acquire();
                   fork[secondfork].acquire();
                   System.out.println("philospher" + p + "is eating");
                   Thread.sleep(1000);
                   System.out.println("philospher" + p + "finished");
                   fork[firstfork].release();
                   fork[secondfork].release();
               }
               catch (Exception e)
               {
                   System.out.println(e);
               }
            });
            t.start();
        }
    }
}
