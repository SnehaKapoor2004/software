package Algorithm;

public class ll3 {
    class Node
    {
        int item;
        Node next;
        Node prev;
        Node(int item)
        {
            this.item=item;
            next=null;
            prev=null;
        }
    }
    Node head=null;
    Node tail=null;
    void inserAtFront(int val)
    {
        Node newNode = new Node(val);
        if(head==null)
        {
            head=tail=newNode;
            return;
        }
        newNode.next=head;
        head.prev=newNode;
        head=newNode;
    }
    void insertAtEnd(int val)
    {
        Node newNode = new Node(val);
        if(head==null)
        {
            head=tail=newNode;
            return;
        }
        newNode.prev=tail;
        tail.next=newNode;
        tail=newNode;
    }
    void deleteAtFront()
    {
        if(head==null)
        {
            return;
        }
        if(head==tail)
        {
            head=tail=null;
            return;
        }
        head=head.next;
        head.prev=null;
    }
    void deleteAtEnd()
    {
        if(head==null)
        {
            return;
        }
        if(head==tail)
        {
            head=tail=null;
            return;
        }
        tail=tail.prev;
        tail.next=null;
    }
    boolean search(int idx)
    {
        Node temp=head;
        while(temp!=null)
        {
            if(temp.item==idx)
            {
                return true;
            }
            temp=temp.next;
        }
        return false;
    }
    void display()
    {
        if(head==null)return;
        Node temp=head;
        while(temp!=null)
        {
            System.out.print(temp.item + " ");
            temp=temp.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        ll3 l1 =new ll3();
        l1.inserAtFront(10);
        l1.inserAtFront(20);
        l1.inserAtFront(30);
        l1.inserAtFront(40);
        l1.display();
        l1.insertAtEnd(60);
        l1.insertAtEnd(70);
        l1.display();
        l1.deleteAtFront();
        l1.display();
        l1.deleteAtEnd();
        l1.display();
        System.out.println(l1.search(30));
    }
}
