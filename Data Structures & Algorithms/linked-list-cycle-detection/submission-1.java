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
    public boolean hasCycle(ListNode head) {
       Map <ListNode, Integer> store = new HashMap <>();
        ListNode curr = head;
        int i = 0;
        while (curr != null){
            if (!store.containsKey(curr)){
                store.put(curr, i);
                curr = curr.next;
            }
            else{
                return true;
            }
        }
        return false;
    }
}
