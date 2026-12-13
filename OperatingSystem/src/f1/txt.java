package f1;

import java.util.concurrent.Semaphore;

public class txt {
    public static void main(String[] args) {
        int N=5;
        Semaphore[] forks=new Semaphore[N];
        for(int i=0; i<N; i++)
        {
            forks[i]=new Semaphore(1);
        }
        for(int i=0; i<N; i++)
        {
            int philospher=i;
            int left=philospher;
            int right=(philospher+1)%N;
            int firstfork=Math.min(left, right);
            int secondfork=Math.max(left, right);
            Thread t=new Thread(()->{
               try
               {
                   System.out.println("Philospher " + philospher + " is hungry");
                   forks[firstfork].acquire();
                   forks[secondfork].acquire();
                   System.out.println("philospher " + philospher + " is eating");
                   Thread.sleep(1000);
                   System.out.println("philospher " + philospher + "finished");
                   forks[firstfork].release();
                   forks[secondfork].release();
               }
               catch(Exception e)
               {
                   System.out.println(e);
               }
            });
            t.start();
        }
    }
}
