package Algorithm;

public class que {
    private int[] arr;
    int capacity;
    int size;
    que(int capacity)
    {
        arr=new int[capacity];
        this.capacity=capacity;
        size=0;
    }
    public boolean isFull()
    {
        return size==capacity;
    }
    public boolean isEmpty()
    {
        return size==0;
    }
    public void enqueue(int val)
    {
        if(isFull())
        {
            return;
        }
        arr[size]=val;
        size++;
    }
    public void dequeue()
    {
        if(isEmpty())
        {
            return;
        }
        for(int i=1; i<size; i++)
        {
            arr[i-1]=arr[i];
        }
        size--;
    }
    int getFront()
    {
        return arr[0];
    }
    int getRare()
    {
        return arr[size-1];
    }
    void display()
    {
        if(isEmpty())
        {
            return;
        }
        for(int i=0; i<size; i++)
        {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        que q =new que(5);
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.enqueue(4);
        q.enqueue(5);
        q.display();
        q.dequeue();
        q.display();
        q.dequeue();
        q.display();
        System.out.println(q.isEmpty());
        System.out.println(q.isFull());
        System.out.println(q.getFront());
        System.out.println(q.getRare());

    }
}
