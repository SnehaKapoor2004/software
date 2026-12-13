package Algorithm;
class CircularLinkedList {
    class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    Node head = null;
    Node tail = null;
    void insertAtFront(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            tail.next = head;
            return;
        }
        newNode.next = head;
        head = newNode;
        tail.next = head;
    }
    void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            tail.next = head;
            return;
        }

        tail.next = newNode;
        tail = newNode;
        tail.next = head;
    }
    void deleteAtFront() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        if (head == tail) {
            head = tail = null;
            return;
        }
        head = head.next;
        tail.next = head;
    }
    void deleteAtEnd() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        if (head == tail) {
            head = tail = null;
            return;
        }
        Node temp = head;
        while (temp.next != tail) {
            temp = temp.next;
        }
        tail = temp;
        tail.next = head;
    }
    boolean search(int value) {
        if (head == null) {
            return false;
        }
        Node temp = head;
        while (temp.next != head) {
            if (temp.data == value) {
                return true;
            }
            temp = temp.next;
        }
        if (temp.data == value) {
            return true;
        }
        return false;
    }
    void display() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node temp = head;
        while (temp.next!= head) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.print(temp.data);

        System.out.println();
    }


    // Main Function
    public static void main(String[] args) {
        CircularLinkedList list = new CircularLinkedList();
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtFront(5);
        System.out.print("List: ");
        list.display();
        list.deleteAtFront();
        System.out.print("After deleting front: ");
        list.display();
        list.deleteAtEnd();
        System.out.print("After deleting end: ");
        list.display();
        System.out.println("Search 20: " + list.search(20));
        System.out.println("Search 50: " + list.search(50));
    }
}
