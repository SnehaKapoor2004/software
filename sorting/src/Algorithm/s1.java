package Algorithm;

public class s1 {
    private int[] arr;
    int capacity;
    int top;
    public s1(int size)
    {
        arr=new int[size];
        capacity=size;
        top=-1;
    }
    public boolean isEmpty()
    {
        return top==-1;
    }
    public boolean isFull()
    {
        return top==capacity-1;
    }
    public void push(int val)
    {
        if(isFull())
        {
            return;
        }
        arr[++top]=val;
    }
    public int pop()
    {
        if(isEmpty())return -1;
        return arr[top--];
    }
    public int size()
    {
        return top+1;
    }
    public int peek()
    {
        if(isEmpty())return -1;
        return arr[top];
    }
    public void display()
    {
        if(isEmpty())return;
        for(int i=top; i>=0; i--)
        {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        s1 stack=new s1(5);
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);
        stack.display();
        stack.pop();
        stack.display();
        stack.pop();
        stack.display();
        System.out.println(stack.peek());
        System.out.println(stack.isEmpty());
        System.out.println(stack.isFull());
    }
}
