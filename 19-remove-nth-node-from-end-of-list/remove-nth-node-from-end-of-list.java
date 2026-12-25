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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        
        ListNode dummy = new ListNode(0, head);
        ListNode s = dummy;
        ListNode f = head;
        for(int i = 0; i < n; i++) {
            f = f.next;
        }

        //f is n ahead of
        while(f != null) {
            s = s.next;
            f = f.next;
        }

        //reached end
        s.next = s.next.next;
        return dummy.next;
    }

    //0 -> 1 -> null
    /*

        s = 0
        f = 1
        n = 1

        f = null
        s.next = s.next.next

        0 -> null

    */

    /*

        from end, initialize fast and slow ptr

        push fast n ahead of slow 

        when fast reaches end --> remove that node

    */
}