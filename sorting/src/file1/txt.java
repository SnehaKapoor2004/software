package file1;

public class txt {
    private int[] arr;
    int capacity;
    int top;
    public txt(int size)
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
            System.out.print(arr[i]+ " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        txt st=new txt(5);
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.display();
        st.pop();
        st.display();
        st.pop();
        st.display();
        System.out.println(st.peek());
        System.out.println(st.isEmpty());
        System.out.println(st.isFull());
    }
}
