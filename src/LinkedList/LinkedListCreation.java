package LinkedList;


class Node
{
    int value;
    Node next;

    Node(int value)
    {
        this.value = value;
        this.next = null;
    }
}
public class LinkedListCreation {
    public static void main(String[] args)
    {
        Node n1 = new Node(10);
        Node n2 = new Node(20);
        Node n3 = new Node(30);
        Node n4 = new Node(40);

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;

        Node head = n1;
        Node curr = head;

        while(curr != null)
        {
            System.out.print(curr.value + "-->");
            curr= curr.next;
        }
        System.out.println("null");
    }
}
