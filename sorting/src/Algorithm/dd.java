package Algorithm;

public class dd {
    class Node
    {
        int data;
        Node prev;
        Node next;
        Node (int data)
        {
            this.data=data;
            prev=null;
            next=null;
        }
    }
    Node head=null;
    Node tail=null;

    void insertATfront(int data)
    {
        Node newNode=new Node(data);
        if(head==null)
        {
            head=tail=newNode;
            return;
        }
        newNode.next=head;
        head.prev=newNode;
        head=newNode;
    }
    void insertAtEnd(int data)
    {
        Node newNode=new Node (data);
        if(head==null)
        {
            head=tail=newNode;
            return;
        }
        newNode.prev=tail;
        tail.next=newNode;
        tail=newNode;
    }
    void deleteAtfront()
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
    boolean search(int data)
    {
        Node temp=head;
        while(temp!=null)
        {
            if(temp.data==data)
            {
                return true;
            }
            temp=temp.next;
        }
        return false;
    }
    void display()
    {
        Node temp=head;
        while(temp!=null)
        {
            System.out.print(temp.data );
            if(temp.next!=null)
            {
                System.out.print("->");
            }
            temp=temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        dd list=new dd();
        list.insertATfront(4);
        list.insertATfront(5);
        list.insertAtEnd(6);
        list.display();
        list.deleteAtEnd();
        list.display();
        list.deleteAtfront();
        list.display();
        System.out.println(list.search(5));

    }
}
