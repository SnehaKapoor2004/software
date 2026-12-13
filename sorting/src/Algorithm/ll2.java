package Algorithm;

public class ll2 {
    class Node{
        int item;
        Node next;
        Node(int item)
        {
            this.item=item;
            next=null;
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
            tail.next=head;
            return;
        }
        newNode.next=head;
        head=newNode;
        tail.next=head;
    }
    public void insertAtEnd(int val)
    {
        Node newNode = new Node(val);
        if(head==null)
        {
            head=tail=newNode;
            tail.next=head;
            return;
        }
        tail.next=newNode;
        tail=newNode;
        tail.next=head;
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
        tail.next=head;
    }
    public void deleteAtEnd()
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
        Node temp=head;
        while(temp.next!=tail)
        {
            temp=temp.next;
        }
        tail=temp;
        tail.next=head;
    }
    boolean search(int idx)
    {
        if(head==null)return false;
        Node temp=head;
        while(temp.next!=head)
        {
            if(temp.item==idx)
            {
                return true;
            }
            temp=temp.next;
        }
        if(temp.item==idx)return true;
        return false;
    }
    void display()
    {
        if(head==null)return;
        Node temp=head;
        while(temp.next!=head)
        {
            System.out.print(temp.item + " ");
            temp=temp.next;
        }
        System.out.print(temp.item);
        System.out.println();
    }
    public static void main(String[] args) {
        ll2 l1=new ll2();
        l1.insertAtFront(1);
        l1.insertAtFront(2);
        l1.insertAtFront(3);
        l1.insertAtFront(4);
        l1.display();
        l1.insertAtEnd(5);
        l1.insertAtEnd(6);
        l1.display();
        l1.deleteAtEnd();
        l1.display();
        l1.deleteAtFront();
        l1.display();
        System.out.println(l1.search(4));
    }
}
