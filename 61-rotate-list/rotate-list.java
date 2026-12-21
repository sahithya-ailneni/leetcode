/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    int c=1;
    private ListNode findnewnode(ListNode head,int k){
        ListNode temp1=head;
        while(temp1!=null){
            if(c==k){
                return temp1;
            }
            c++;
            temp1=temp1.next;
        }
        return temp1;
    }
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) return head;
        ListNode temp=head;

        int len=1;
        while(temp.next!=null){
            len++;
            temp=temp.next;
        }
        if(k%len==0){
            return head;
        }
                temp.next=head;

        k=k%len;
        ListNode newTail = findnewnode(head, len - k);
        ListNode newHead = newTail.next;
        newTail.next = null;
 return newHead;
    }
}