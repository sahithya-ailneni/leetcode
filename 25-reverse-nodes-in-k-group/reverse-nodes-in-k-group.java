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
    private ListNode findkthnode(ListNode temp,int k){
            k--;
           while(temp!=null && k>0){
            k--;
            temp=temp.next;
           }
            return temp;
        }
    private ListNode  reverselinkedlist(ListNode temp){
        ListNode prev=null;
        ListNode rev=temp;
        while(rev!=null){
            ListNode front=rev.next;
            rev.next=prev;
            prev=rev;
            rev=front;
        }
        return prev;
    }
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp=head;
        ListNode prevlast=null;
        while(temp!=null){
        ListNode kthnode=findkthnode(temp,k);
        if(kthnode==null){
            if(prevlast!=null) prevlast.next=temp;
            break;
        }
        ListNode newnode=kthnode.next;
        kthnode.next=null;
        reverselinkedlist(temp);
        if(temp==head){
        head=kthnode;
        }else{
            prevlast.next=kthnode;
        }
       prevlast=temp;
       temp=newnode;
        }
        return head;
        
    }
}