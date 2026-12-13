package Algorithm;

public class linkedlist1 {
    class Node
    {
        int item;
        Node next;

        Node(int item)
        {
            this.item=item;
            next=null;
        }
    }
    Node head=null;
    public void insertAtFront(int val)
    {
        Node newNode = new Node(val);
        if(head==null)
        {
            head=newNode;
            return;
        }
        newNode.next=head;
        head=newNode;
    }
    public void insertAtEnd(int val)
    {
        Node newNode=new Node(val);
        if(head==null)
        {
            head=newNode;
            return;
        }
        Node temp=head;
        while(temp.next!=null)
        {
            temp=temp.next;
        }
        temp.next=newNode;
    }
    public void deleteAtFront()
    {
        if(head==null)return;
        head=head.next;
    }
    public void deleteAtEnd()
    {
        if(head==null)return;
        Node temp=head;
        while(temp.next.next!=null)
        {
            temp=temp.next;
        }
        temp.next=null;
    }
    int getidx(int idx)
    {
        int count=0;
        Node temp=head;
        while(temp!=null)
        {
            if(count==idx)
            {
                return temp.item;
            }
            temp=temp.next;
            count++;
        }
        return -1;
    }
    void display()
    {
        if(head==null)return;
        Node temp=head;
        while(temp!=null)
        {
            System.out.print(temp.item);
            if(temp.next!=null)
            {
                System.out.print("->");
            }
            temp=temp.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        linkedlist1 l1=new linkedlist1();
        l1.insertAtFront(1);
        l1.insertAtFront(2);
        l1.insertAtFront(3);
        l1.insertAtFront(4);
        l1.display();
        l1.insertAtEnd(5);
        l1.insertAtEnd(6);
        l1.display();
        l1.deleteAtFront();
        l1.display();
        l1.deleteAtEnd();
        l1.display();
        System.out.println(l1.getidx(3));
    }
}
