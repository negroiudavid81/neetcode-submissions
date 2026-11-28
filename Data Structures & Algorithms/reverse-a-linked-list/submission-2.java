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
        ListNode answer = head;
        if (head != null && head.next != null) {
            ListNode curr = head;
            while (curr.next.next != null) {
                curr = curr.next;
            }
            answer = curr.next;
            curr.next = null;
            answer.next = reverseList(head);
        }
        return answer;
    }
}
