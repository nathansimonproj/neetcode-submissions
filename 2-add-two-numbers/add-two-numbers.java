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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        
        ListNode l = new ListNode();
        ListNode dummy = l;

        boolean carry = false;

        //sum >= 10, curr = sum -= 10, next += 1
        while(l1 != null || l2 != null || carry) {

            if(l1 == null && l2 == null) {
                dummy.next = new ListNode(1);
                break;
            }
            int sum = 0;

            if(l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }

            if(l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }

            //modify the sum
            if(carry) {
                sum++;
                carry = false;
            }

            if(sum >= 10) {
                sum -= 10;
                carry = true;
            }

            dummy.next = new ListNode(sum);
            dummy = dummy.next;
        }

        return l.next;
    }
}