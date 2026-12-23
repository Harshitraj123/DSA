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
    public ListNode reverseLinkedList(ListNode head ){
        ListNode prev=null;
        ListNode temp=head;
        while(temp!=null){
            ListNode front=temp.next;
            temp.next=prev;
            prev=temp;
            temp=front;
        }
        return  prev;
    }
    public ListNode findKthNode(ListNode temp,int k){
        if(temp==null)
        return null;
        while(temp!=null && k>1){
            k--;
            temp=temp.next;
        }
        return temp;
    }
    public ListNode reverseKGroup(ListNode head, int k) {
       if(head==null || k<=1)
       return head; 
       ListNode temp=head;
       ListNode prev=null;
       while(temp!=null){
        ListNode kthNode=findKthNode( temp, k);
        if(kthNode==null){
            if(prev!=null)
            prev.next=temp;
            break;
            
        }
        ListNode nextNode=kthNode.next;
        kthNode.next=null;
        ListNode newHead=reverseLinkedList(temp);
        if(temp==head){
            head=newHead;
        }
        else{
            prev.next=newHead;
        }
        temp.next=nextNode;
        prev=temp;
        temp=nextNode;
       }
    return head;
    }
}