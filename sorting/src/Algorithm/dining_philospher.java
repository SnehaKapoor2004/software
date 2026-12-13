package Algorithm;

import java.util.concurrent.Semaphore;

public class dining_philospher {
    public static void main(String[] args) {
        int n=5;
        Semaphore[] forks=new Semaphore[n];
        for(int i=0; i<n; i++)
        {
            forks[i]=new Semaphore(1);
        }
        for(int i=0; i<n; i++)
        {
            int p=i;
            int left=p;
            int right=(p+i)%n;
            int firstfork=Math.max(left, right);
            int secondfork=Math.min(left, right);

            Thread t=new Thread(()->
            {
                try {
                    System.out.println("philospher" + p + " is hungry");
                    forks[firstfork].acquire();
                    forks[secondfork].acquire();
                    System.out.println("philospher" + p + " is eating");
                    Thread.sleep(1000);
                    System.out.println("philospher" + p + " Finished");
                    forks[firstfork].release();
                    forks[secondfork].release();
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

