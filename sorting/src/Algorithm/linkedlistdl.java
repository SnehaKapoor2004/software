package Algorithm;

public class linkedlistdl {
    class Node
    {
        int data;
        Node next;
        Node prev;
        Node(int data)
        {
            this.data=data;
            next=null;
            prev=null;
        }
    }
    Node head=null;
    Node tail=null;
    void insertAtFront(int val)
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
        Node newNode =new Node(val);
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
        if(head==null)return;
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
            if(temp.data==idx)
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
            System.out.print(temp.data + " ");
            temp=temp.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        linkedlistdl l1=new linkedlistdl();
        l1.insertAtFront(5);
        l1.insertAtFront(6);
        l1.insertAtFront(7);
        l1.insertAtFront(8);
        l1.display();
        l1.insertAtEnd(9);
        l1.insertAtEnd(10);
        l1.display();
        l1.deleteAtFront();
        l1.display();
        l1.deleteAtEnd();
        l1.display();
        System.out.println(l1.search(6));
    }
}
