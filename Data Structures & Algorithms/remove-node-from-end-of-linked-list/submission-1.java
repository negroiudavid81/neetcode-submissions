class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode left = head;
        ListNode right = head;
        // if (n==0){
        //     if(left.next == null){
        //         return null;
        //     }
        //     while(left.next.next!=null){
        //         left=left.next;
        //     }
        //     left.next = left.next.next;
        //     return head;
        // }
        // else{
            for (int i = 0; i < n-1; i++){
                right = right.next;
            }
            if (right.next == null){
                return head.next;
            }
            else {
                right = right.next;
                while (right.next!=null){
                    right = right.next;
                    left = left.next;
                }
                left.next = left.next.next;
                return head;
            }
        // }
        
    }
}
