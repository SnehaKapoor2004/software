package Algorithm;

public class s {
    int[] arr;
    int capacity;
    int top;

    s(int capacity) {
        arr = new int[capacity];
        this.capacity = capacity;
        top = -1;
    }

    public boolean isfull() {
        return top == capacity - 1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public void push(int val) {
        if (isfull()) {
            return;
        }
        arr[++top] = val;
    }

    public int pop() {
        if (isEmpty()) {
            return -1;
        }
        return arr[top--];
    }

    public int peek() {
        if (isEmpty()) {
            return -1;
        }
        return arr[top];
    }

    public void display() {
        if (isEmpty()) {
            return;
        }
        for (int i = top; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        s st = new s(5);
        st.push(1);
        st.push(2);
        st.push(3);
        st.display();
        st.pop();
        st.display();
        System.out.println(st.isEmpty());
        System.out.println(st.isfull());
        System.out.println(st.peek());

    }
}

