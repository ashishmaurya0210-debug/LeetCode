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
    public ListNode deleteDuplicates(ListNode head) {
        if(head == null) {
            return null;
        }

        ListNode index = head;

        ListNode prev = null;
        ListNode curr = head;

        while(curr != null) {
            if(prev != null && prev.val != curr.val) {
                index.next = curr;
                index = curr;
            }
            prev = curr;
            curr = curr.next;
        }

        index.next = null;

        return head;
    }
}