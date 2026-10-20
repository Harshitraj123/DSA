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
    public ListNode middleTwoList(ListNode head) {
        if (head == null) {
            return null;
        }
        ListNode slow = head;
        ListNode fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public ListNode mergeTwoList(ListNode L1, ListNode L2) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        while (L1 != null && L2 != null) {
            if (L1.val <= L2.val) {
                tail.next = L1;
                L1 = L1.next;
            } 
            else {
                tail.next = L2;
                L2 = L2.next;
            }
            tail = tail.next;
        }
        if (L1 != null) {
            tail.next = L1;
        }
        if (L2 != null) {
            tail.next = L2;
        }
        return dummy.next;
    }
    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode middle = middleTwoList(head);
        ListNode right = middle.next;
        middle.next = null;
        ListNode left = head;
        left = sortList(left);
        right = sortList(right);
        return mergeTwoList(left, right);
    }
}