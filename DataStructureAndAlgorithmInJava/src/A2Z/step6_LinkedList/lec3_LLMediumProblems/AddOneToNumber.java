package A2Z.step6_LinkedList.lec3_LLMediumProblems;

import static A2Z.step6_LinkedList.lec3_LLMediumProblems.ReverseLinkedList.reverseList;

/*
Given the head of a singly linked list representing a non-negative integer, add one to the number and return the updated linked list. The head node stores the most significant digit, and each node stores one digit.

Example 1
Input: head = [2, 3, 4]

Output: [2, 3, 5]

Explanation: Only the last digit changes because no carry moves left.

Example 2
Input: head = [9, 9, 9]

Output: [1, 0, 0, 0]

Explanation: Carry passes across every digit, so one extra head node is created.


*/

public class AddOneToNumber {
    static void main() {
        Node head = new Node(9);
        head.next = new Node(9);
        head.next.next = new Node(9);
        Node.printLinkedList(head);
        Node result = addOneToNumber(head);
        Node.printLinkedList(result);
    }

    private static Node addOneToNumber(Node head) {
        head=reverseList(head);
        Node temp=head;
        int carry=1;
        while(temp!=null){
            temp.data= temp.data+carry;
            if(temp.data<10){
                carry=0;
                break;
            }
            else{
                temp.data=0;
                carry=1;
            }
            temp=temp.next;
        }

        if(carry==1){
            Node newNode=new Node(1);
            head=reverseList(head);
            newNode.next=head;
            return newNode;
        }
        head=reverseList(head);
        return head;
    }
}
