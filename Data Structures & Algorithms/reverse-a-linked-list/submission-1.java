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
    public ListNode reverseList(ListNode head) {
        if (head != null && head.next != null) {
            ListNode prev = head;
            ListNode curr = head;

            while (curr.next != null) {
                curr = curr.next;
            }
            curr.next = head;
            head = curr;
            prev = head;
            curr = prev;
            while (prev.next.next != prev) {
                while (curr.next != prev) {
                    curr = curr.next;
                }
                curr.next = prev.next;
                prev.next = curr;
                prev = prev.next;
            }
            prev.next.next = null;
        }
        return head;
    }
}