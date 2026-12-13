package Algorithm;

public class l1 {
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
    void insertAtFront(int val)
    {
        Node newNode=new Node(val);
        if(head==null)
        {
            head=newNode;
            return;
        }
        newNode.next=head;
        head=newNode;
    }
    void insertAtEnd(int val)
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
    void deleteAtFront()
    {
        if(head==null)return;
         head=head.next;
    }
    void deleteAtEnd()
    {
        if(head==null)return;
        Node temp=head;
        while(temp.next.next!=null)
        {
            temp=temp.next;
        }
        temp.next=null;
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
        l1 ll =new l1();
        ll.insertAtFront(1);
        ll.insertAtFront(2);
        ll.display();
        ll.insertAtEnd(3);
        ll.insertAtEnd(4);
        ll.display();
        ll.deleteAtFront();
        ll.display();
        ll.deleteAtEnd();
        ll.display();
    }
}
