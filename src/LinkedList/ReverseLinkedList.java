package LinkedList;

class ListNode
{
    int value;
    ListNode next;

    ListNode(int value)
    {
        this.value = value;
        this.next = null;
    }
}



public class ReverseLinkedList {

    public static ListNode reverseLinkedList(ListNode head)
    {
        ListNode prev = null;
        ListNode current = head;

        System.out.println("Reverse Linkedlist : ");
        while(current != null)
        {
            ListNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        return prev;

    }
    public static void printList(ListNode head)
    {
        ListNode curr = head;


        while(curr != null)
        {
            System.out.print(curr.value + "-->");
            curr= curr.next;
        }
        System.out.println("null");
    }
    public static void main(String[] args)
    {
        ListNode n1 = new ListNode(1);
        ListNode n2 = new ListNode(2);
        ListNode n3 = new ListNode(3);
        ListNode n4 = new ListNode(4);

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;

        ListNode head = n1;
        System.out.println("Input Linked List : ");
        printList(head);
        ListNode reverseHead = reverseLinkedList(head);
        printList(reverseHead);



    }
}
