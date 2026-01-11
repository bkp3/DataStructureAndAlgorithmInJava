package A2Z.step6_LinkedList.lec3_LLMediumProblems;

public class SortLinkedList {

    static Node findMiddle(Node head){
        Node slow=head;
        Node fast=head.next;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }

    static Node mergeTwoList(Node head1,Node head2){
        Node dummy=new Node(-1);
        Node tmp=dummy;
        while(head1!=null && head2!=null){
            if(head1.data<head2.data){
                tmp.next=head1;
                tmp=head1;
                head1=head1.next;
            }else{
                tmp.next=head2;
                tmp=head2;
                head2=head2.next;
            }
        }
        if(head1!=null){
            tmp.next=head1;
        }else{
            tmp.next=head2;
        }
        return dummy.next;
    }

    static Node mergeSort(Node head){
        if(head==null || head.next==null){
            return head;
        }
        Node mid=findMiddle(head);
        Node leftHead=head;
        Node rightHead=mid.next;
        mid.next=null;
        leftHead=mergeSort(leftHead);
        rightHead=mergeSort(rightHead);
        return mergeTwoList(leftHead,rightHead);
    }

    static void main() {
        Node head=Node.createList();
        Node.printLinkedList(head);

        Node revHead=mergeSort(head);
        Node.printLinkedList(revHead);
    }
}
