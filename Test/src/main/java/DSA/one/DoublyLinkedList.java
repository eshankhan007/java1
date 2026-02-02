package DSA.one;

public class DoublyLinkedList
{


  static class Node{
       int data;
       Node next;
       Node prev;

       Node(int data){
           this.data=data;
           this.next=null;
           this.prev=null;
       }
   }

    public Node head ;



    public static void main(String[] args) {

        DoublyLinkedList dll = new DoublyLinkedList();
        Node head = new Node(10);
        Node temp1 = new Node(20);
        Node temp2 = new Node(30);

        head.next = temp1;
        temp1.prev = head;
        temp1.next = temp2;
        temp2.prev = temp1;

        dll.head = head;
        System.out.println("traverse using iterator");
        traverseUsingIterator(dll.head);

        System.out.println();
        System.out.println("Reverse");
        dll.head = reverse(dll.head);
        traverseUsingIterator(dll.head);

//        System.out.println();
//        System.out.println("Delete Head");
//        dll.head =  deleteHead(dll.head);
//        traverseUsingIterator(dll.head);


        System.out.println();
        System.out.println("Delete Last Node");
        dll.head =  deleteLastNode(dll.head);
        traverseUsingIterator(dll.head);

    }

    public static void traverseUsingIterator(Node head){
        while(head !=null){
            System.out.print(head.data+" ");
            head=head.next;
        }
    }

    public static Node reverse(Node head){

        if(head ==null || head.next ==null)
            return head;

        Node curr = head;
        Node prev = null;

            while( curr != null){
                // swap :: curr.prev and curr.next
                // increment curr
                prev = curr.prev;
                curr.prev = curr.next;
                curr.next = prev;


                curr = curr.prev;
            }
        return prev.prev;
    }


    public static Node deleteHead(Node head) {
        if (head == null || head.next == null)
            return null;
        else {
            head = head.next;
            head.prev = null;
            return head;
        }
    }

    public static Node deleteLastNode(Node head) {
        if (head == null || head.next == null)
            return null;
        Node curr = head;
        while(curr.next != null){
            curr = curr.next;
        }
        curr.prev.next = null;
        return head;
    }

}

