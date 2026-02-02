package DSA.one;

import java.util.zip.ZipEntry;

public class CircularLinkedList {

Node head;

public void traverseUsingIterator(Node node){}
    static class Node{
        int data;
        CircularLinkedList.Node next;

        Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    public static void main(String[] args) {
        Node head = new Node(10);
        head.next = new Node(5);
        head.next.next = new Node(15);
        head.next.next.next = new Node(20);
        head.next.next.next.next = head;

        CircularLinkedList cll = new CircularLinkedList();
        cll.head = head;
        System.out.println("traverse using iterator");
        traversalOfCircularLL(cll.head);

        System.out.println();
        System.out.println(" add element at beginning of the linked list");
        cll.head = insertBeginNaive(cll.head, 100);
        traversalOfCircularLL(cll.head);

        System.out.println();
        System.out.println(" add element at beginning of the linked list efficient method");
        cll.head = insertBeginEfficient(cll.head, 50);
        traversalOfCircularLL(cll.head  );


        System.out.println();
        System.out.println(" add element at End of the linked list");
        cll.head = insertEndNaive(cll.head, 1);
        traversalOfCircularLL(cll.head);

        System.out.println();
        System.out.println(" add element at End of the linked list efficient method");
        cll.head = insertEndEfficient(cll.head, 2);
        traversalOfCircularLL(cll.head  );

        System.out.println();
        System.out.println(" Delete head of the linked list");
        cll.head = deleteHeadNaive(cll.head);
        traversalOfCircularLL(cll.head);


        System.out.println();
        System.out.println(" Delete head of the linked list Efficient method");
        cll.head = deleteHeadEfficient(cll.head);
        traversalOfCircularLL(cll.head);



        System.out.println();
        System.out.println("Delete K th node of the linked list");
        cll.head = deleteKthNodeFromCLL(cll.head ,1);
        traversalOfCircularLL(cll.head);


    }

    private static void traversalOfCircularLL(Node head) {
//        Node curr = head;
//        while (curr.next != head) {
//            System.out.print(curr.data+ " ");
//            curr = curr.next;
//        }
        if (head == null) return;

        System.out.print(head.data + " ");

        for (Node r = head.next; r != head; r = r.next) {
            System.out.print(r.data + " ");
        }
    }

    private static Node insertBeginNaive(Node head, int x) {
        Node temp = new Node(x);
        if(head == null) {
            temp.next = temp;
            return temp;
        }
        Node curr = head;
        while(curr.next != head){
            curr=curr.next;
        }
        curr.next = temp;
        temp.next = head;
        return temp;
    }

    private static Node insertBeginEfficient(Node head, int x) {
        Node temp = new Node(x);
        if(head == null) {
            temp.next = temp;
            return temp;
        }else{
            temp.next = head.next;
            head.next=temp;

            int t = head.data;
            head.data = temp.data;
            temp.data = t;
        }
        return head;
    }

    private static Node insertEndNaive(Node head, int x) {
        Node temp = new Node(x);
        if(head == null) {
            temp.next = temp;
            return temp;
        }
        Node curr = head;
        while(curr.next != head){
            curr=curr.next;
        }
        curr.next = temp;
        temp.next = head;
        return head;
    }

    private static Node insertEndEfficient(Node head, int x) {
        Node temp = new Node(x);
        if(head == null) {
            temp.next = temp;
            return temp;
        }else{
            temp.next = head.next;
            head.next=temp;

            int t = head.data;
            head.data = temp.data;
            temp.data = t;
        }
        return head.next;
    }


    private static Node deleteHeadNaive(Node head) {
        if (head == null) return null;
        if (head.next == head)
            return null;

        Node curr = head;
        while (curr.next != head) {
            curr = curr.next;
        }
        curr.next = head.next;
        return curr.next;

    }

    private static Node deleteHeadEfficient(Node head) {
        if (head == null) return null;
        if (head.next == head)
            return null;
        // copy the data from second node to the head
        head.data = head.next.data;
        // remove the second element reference
        head.next = head.next.next;
        return head;
    }

    private static Node deleteKthNodeFromCLL(Node head, int k) {
        if (head.next == head) return null;
        if( k == 1) deleteHeadEfficient(head);
        else {
            Node curr = head;
            for (int i = 0; i < k - 2; i++) {
                curr = curr.next;
            }
            curr.next = curr.next.next;
        }
        return head;
    }
}
