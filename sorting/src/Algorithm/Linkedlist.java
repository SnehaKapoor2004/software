package Algorithm;
class Linkedlist {
 class Node {
     int item;
     Node next;

     Node(int item) {
         this.item = item;
         next = null;
     }
 }
     Node head=null;
 void insertAtFront(int data)
 {
     Node newNode=new Node(data);
     if(head==null)
     {
         head=newNode;
         return;
     }
     newNode.next=head;
     head=newNode;
 }
 void insertAtEnd(int data)
 {
     Node newNode=new Node(data);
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
 int get(int idx)
 {
     Node temp=head;
     int count=0;
     while(temp!=null)
     {
         if(count==idx)
         {
             return temp.item;
         }
         count++;
         temp=temp.next;
     }
     return -1;
 }
 void deleteAtFront()
 {
     if(head==null)return;
     head=head.next;
 }

 void deleteAtEnd()
 {
     if(head==null)return;
     if(head.next==null)
     {
         head=null;
         return;
     }
     Node temp=head;
     while(temp.next.next!=null)
     {
         temp=temp.next;
     }
     temp.next=null;
 }
 void display()
 {
     Node temp=head;
     while(temp!=null)
     {
         System.out.print(temp.item + " ->");
         temp=temp.next;
     }
     System.out.println("null");
 }
    public static void main(String[] args) {
        Linkedlist list = new Linkedlist();
        list.insertAtFront(30);
        list.insertAtFront(20);
        list.insertAtFront(10);
        list.display();
        list.insertAtEnd(40);
        list.insertAtEnd(50);
        list.display();
        System.out.println(list.get(2));
        list.deleteAtFront();
        list.display();
        list.deleteAtEnd();
        list.display();
    }
}