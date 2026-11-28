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
    public ListNode mergeKLists(ListNode[] lists) {
        List<ListNode> list = new ArrayList<>(Arrays.asList(lists));
        if (list.size() == 0 || list.size() == 1){
            return null;
        }
        else{
            while (list.size() > 1){
            ListNode x = list.remove(1);
            ListNode y= list.remove(0);
            ListNode z = mergeTwoLists(x,y);
            list.add(z);}
            return list.remove(0);
        }

    }
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null && list2 == null){
            return null;
        }
        if (list1 == null){
            return list2;
        }
        if (list2 == null){
            return list1;
        } 
        if (list1.val < list2.val){
            ListNode answer = list1;
            list1 = list1.next;
            answer.next = mergeTwoLists(list1,list2);
            return answer;
        }
        else {
            ListNode answer = list2;
            list2 = list2.next;
            answer.next = mergeTwoLists(list1,list2);
            return answer;
        }
    }
}
