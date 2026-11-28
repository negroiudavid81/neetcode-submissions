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
        ListNode curr = head;
        Stack <ListNode> s = new Stack <>();
        if (head == null){
            return head;
        }
        while (curr != null){
            s.push(curr);
            curr = curr.next;
        }
        head = s.pop();
        curr = head;
        while (!s.isEmpty()){
            curr.next = s.pop();
            curr = curr.next;
        }
        curr.next = null;
        return head;
    }
}
