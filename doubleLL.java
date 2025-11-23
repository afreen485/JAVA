class Node {
    int data;
    Node next;
    Node prev;

    public Node(int data) {
        this.data = data;
        /*this.next = null;
        this.prev = null;*/
    }
}

class DoublyLinkedList {
    Node head;

    public void addNode(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
            newNode.prev = temp;
        }
    }

    public void deleteNode(int data) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        if (head.data == data) 
        {
            head = head.next;
            if (head != null) {
                head.prev = null;
            }
            return;
        }
        Node temp = head;
        while (temp.next != null) 
        {
            if (temp.next.data == data) 
            {
                temp.next = temp.next.next;
                if (temp.next != null) 
                {
                    temp.next.prev = temp;
                }
                return;
            }
            temp = temp.next;
        }
        System.out.println("Element not found");
    }

    public void displayList() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}

public class doubleLL {
    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();
        dll.addNode(10);
        dll.addNode(20);
        dll.addNode(30);
        dll.addNode(40);
        dll.addNode(50);

        System.out.println("Original List:");
        dll.displayList();

        dll.deleteNode(30);

        System.out.println("List after deletion:");
        dll.displayList();
    }
}

