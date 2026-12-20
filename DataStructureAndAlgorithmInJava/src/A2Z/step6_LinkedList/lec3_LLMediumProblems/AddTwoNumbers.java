package A2Z.step6_LinkedList.lec3_LLMediumProblems;

/*

Given the heads of two singly linked lists representing two non-negative integers, add the numbers and return the sum as a new linked list. Each node stores one digit, and digits appear in reverse order, so the head node stores the unit digit.

Example 1
Input: l1 = [2, 4, 3], l2 = [5, 6, 4]

Output: [7, 0, 8]

Explanation: Stored numbers are 342 and 465. Sum equals 807, so reverse-order list becomes [7, 0, 8].




*/


/*
2 4 3
5 6 7 9
7 0 1 0 1


*/

public class AddTwoNumbers {
    static void main() {
        Node head1 = new Node(2);
        head1.next = new Node(4);
        head1.next.next = new Node(3);

        Node head2 = new Node(5);
        head2.next = new Node(6);
        head2.next.next = new Node(7);
        head2.next.next.next = new Node(9);

        Node.printLinkedList(head1);
        Node.printLinkedList(head2);

        Node resultHead = addTwoNumbers(head1, head2);
        Node.printLinkedList(resultHead);
    }

    private static Node addTwoNumbers(Node l1, Node l2) {
        Node dummy=new Node(0);
        Node tmp=dummy;
        int carry=0;
        while(l1!=null || l2!=null || carry!=0){
            int sum=0;
            if(l1!=null){
                sum+=l1.data;
                l1=l1.next;
            }
            if(l2!=null) {
                sum += l2.data;
                l2 = l2.next;
            }
            sum+=carry;
            carry=sum/10;
            tmp.next=new Node(sum%10);
            tmp=tmp.next;
        }
        return dummy.next;
    }

}
