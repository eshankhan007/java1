package DSA.one;

public class SinglyLinkedList
{


  static class Node{
       int data;
       Node next;

       Node(int data){
           this.data=data;
           this.next=null;
       }
   }

    Node head ;



    public static void main(String[] args) {

        SinglyLinkedList sll =  new SinglyLinkedList();
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);
        node1.next = node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = node5;
        sll.head = node1;
        System.out.println("traverse using iterator");
        traverseUsingIterator(sll.head);

        System.out.println();
        System.out.println("traverse using Recursion");
        traverseUsingRecursion(sll.head);

        System.out.println();
        System.out.println("Insert Begining of the LinkedList");
        traverseUsingIterator(insertBegin(sll.head, 50));


        System.out.println();
        System.out.println("Insert End of the LinkedList");
        traverseUsingRecursion(insertEnd(sll.head, 50));


        System.out.println();
        System.out.println("Insert At a given position of the LinkedList");
        traverseUsingRecursion(insertAtAGivenPosition(sll.head, 100 , 2));



        System.out.println();
        System.out.println("After Delete First Node of the LinkedList");
        traverseUsingRecursion(deleteFirstNode(sll.head));


        System.out.println();
        System.out.println("After Delete Last Node of the LinkedList");
        traverseUsingRecursion(deleteLastNode(sll.head));


        System.out.println();
        System.out.println("Search element 100 in the LinkedList : "+searchElementsInLinkedList(sll.head , 100));
        System.out.println("Search element 1000 in the LinkedList : "+searchElementsInLinkedList(sll.head , 1000));
        System.out.println("Search element 1000 in the LinkedList : "+searchElementsInLinkedList(null , 1000));



    }

    public static void traverseUsingIterator(Node head){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
    }

    public static void traverseUsingRecursion(Node head){
        if(head==null){
            return;
        }
        System.out.print(head.data+" ");
        traverseUsingRecursion(head.next);
    }

    public static Node insertBegin(Node head, int data){
        Node newNode = new Node(data);
        newNode.next = head;
        return newNode;
    }

    public static Node insertEnd(Node head, int data){
        Node newNode = new Node(data);
        Node temp = head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next = newNode;
        return head;
    }

    public static Node insertAtAGivenPosition(Node head, int data, int pos){
        Node temp = new Node(data);
        if(pos==1){
            temp.next = head;
            return temp;
        }
        Node curr = head;
        for (int i = 1; i < pos - 2 && curr != null; i++) {
            curr = curr.next;
        }
        if(curr==null)
            return head;

        temp.next = curr.next;
        curr.next = temp;

        return head;
    }

    public static Node deleteFirstNode(Node head){
        return head.next;
    }

    public static Node deleteLastNode(Node head){
        if(head==null && head.next==null){
            return null;
        }

        Node curr = head;
        while(curr.next.next != null){
            curr=curr.next;
        }
        curr.next = null;
        return head;
    }

    public static int searchElementsInLinkedList(Node head, int x){

        Node curr = head;
        int count = 0;
        while(curr!=null){
            count++;
            if(curr.data==x){
                return count;
            }
            curr=curr.next;
        }
        return -1;
    }


}

