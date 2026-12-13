package Algorithm;

public class cc {
    class Node
    {
        int data;
        Node next;
        Node(int data)
        {
            this.data=data;
            next=null;
        }
    }
    Node head=null;
    Node tail=null;

    void insertAtFront(int val)
    {
        Node newNode=new Node (val);
        if(head==null)
        {
            head=tail=newNode;
            return;
        }
        newNode.next=head;
        head=newNode;
        tail.next=head;
    }
    void insertAtEnd(int val)
    {
        Node newNode=new Node(val);
        if(head==null)
        {
            head=tail=newNode;
            return;
        }
        tail.next=newNode;
        tail=newNode;
        tail.next=head;
    }
    void deleteAtFront()
    {
        if(head==null)return;
        if(head==tail)
        {
            head=tail=null;
            return;
        }
        head=head.next;
        tail.next=head;
    }
    void deleteAtEnd()
    {
        if(head==null)return;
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
    boolean search(int val)
    {
        if(head==null)return false;
        Node temp=head;
        while(temp.next!=head)
        {
            if(temp.data==val)
            {
                return true;
            }
            temp=temp.next;
        }
        if(temp.data==val)return true;
        return false;
    }
    void display()
    {
        if(head==null) {
            return;

        }
        Node temp=head;
       // System.out.println(temp.data);
      //  System.out.println(temp.next.data);

        while(temp.next!=head)
        {
            System.out.print(temp.data + " ");
            temp=temp.next;
        }
        System.out.print(temp.data);
        System.out.println();
    }

    public static void main(String[] args) {
        cc list =new cc();
        list.insertAtFront(5);
        list.insertAtFront(6);
        list.insertAtFront(7);
        list.display();
        list.insertAtEnd(8);
        list.insertAtEnd(9);
       list.display();
        list.deleteAtFront();
        list.display();
        list.deleteAtEnd();
        list.display();
        System.out.println(list.search(7));
        System.out.println(list.search(6));

    }
}
