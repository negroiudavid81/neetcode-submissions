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
        ListNode curr=head;
        ListNode temp = head;
        int index = 0;
        if(curr==null){
            return false;
        }
        while(curr!=null && curr.next!=null){
            curr=curr.next;
            if(temp==curr){
                return true;
            }
            curr=curr.next;
                if(temp==curr){
                return true;
            }
            temp=temp.next;
        }
        return false;
    }
}
