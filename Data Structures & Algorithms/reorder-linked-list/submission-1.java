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
    public void reorderList(ListNode head) {
        Queue <ListNode> q = new LinkedList<>();
        Stack <ListNode> s = new Stack<>();
        ListNode curr = head; 
        int size = 0;
        while (curr != null){
            s.push(curr);
            q.add(curr);
            curr = curr.next;
            size++;
        }
        ListNode top = q.remove();
        curr = top;
        for (int i = 1; i < size; i++){
            if (i % 2 == 1){
                curr.next = s.pop();
            }
            else{
                curr.next = q.remove();
            }
            curr = curr.next;
        }
        curr.next = null;
        head = top;

    }
}
