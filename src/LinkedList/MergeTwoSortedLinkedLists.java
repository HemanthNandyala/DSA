package LinkedList;


import static LinkedList.ReverseLinkedList.printList;

//class ListNode
//{
//    int value;
//    ListNode next;
//
//    ListNode(int value)
//    {
//        this.value = value;
//        this.next = null;
//    }
//}
public class MergeTwoSortedLinkedLists {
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

    public static ListNode merge(ListNode list1_Head, ListNode list2_Head)
    {
        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;

        while(list1_Head != null && list2_Head != null)
        {
            if(list1_Head.value <= list2_Head.value)
            {
                tail.next = list1_Head;
                list1_Head = list1_Head.next;

            }
            else{
                tail.next = list2_Head;
                list2_Head = list2_Head.next;
            }
            tail = tail.next;
        }
        tail.next = (list1_Head != null) ? list1_Head:list2_Head;
        return dummy.next;
    }

    public static void main(String[] args)
    {
        ListNode l1_n1 = new ListNode(1);
        ListNode l1_n2 = new ListNode(2);
        ListNode l1_n3 = new ListNode(4);
        l1_n1.next = l1_n2;
        l1_n2.next = l1_n3;
        ListNode list1_Head = l1_n1;
        ListNode l2_n1 = new ListNode(1);
        ListNode l2_n2 = new ListNode(3);
        ListNode l2_n3 = new ListNode(4);
        l2_n1.next = l2_n2;
        l2_n2.next = l2_n3;
        ListNode list2_Head = l2_n1;
        System.out.println("List1 : ");
        printList(list1_Head);
        System.out.println("List2 : ");
        printList(list2_Head);
        System.out.println("Merged Linked List : ");
        ListNode newHead = merge(list1_Head,list2_Head);
        printList(newHead);
    }
}