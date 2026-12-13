package Algorithm;

public class dll {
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
        Node newNode = new Node (val);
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
        Node newNode = new Node (val);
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
    boolean search(int val)
    {
        Node temp=head;
        while(temp!=null)
        {
            if(temp.data==val)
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
            System.out.print(temp.data);
            if(temp.next!=null)
            {
                System.out.print(" -> ");
            }
            temp=temp.next;
        }
      //  System.out.println("null");
        System.out.println();
    }
    public static void main(String[] args) {
      dll list=new dll();
      list.insertAtFront(1);
      list.insertAtFront(2);
      list.insertAtFront(3);
      list.display();
      list.insertAtEnd(4);
      list.insertAtEnd(5);
      list.display();
      list.deleteAtFront();
      list.display();
      list.deleteAtEnd();
      list.display();
        System.out.println(list.search(3));
    }
}
