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
        
        PriorityQueue<ListNode> pq = new PriorityQueue<>( (a,b) -> a.val - b.val);
        
        //add everything to the pq
        for(ListNode l : lists) {
            if(l != null) {
                pq.offer(l);
            }
        }

        //create result list
        ListNode dummy = new ListNode();
        ListNode res = dummy;

        while(!pq.isEmpty()) {
            //pop first thing, add to list, increment ptr, re offer to pq
            ListNode curr = pq.poll();
            dummy.next = new ListNode(curr.val);
            dummy = dummy.next;

            if(curr.next != null) {
                pq.offer(curr.next);
            }

        }

        return res.next;


    }

    /*

        k lists

        ascending order

        merge these k lists into a single sorted linked list

        brute force for this, check every first node, keep track of the smallest, add it, increment ptr for that specific one

        lists of len n
            n
            m
        O(m * n)

        m is the length of the longest list
        n is the length of lists

        Keep a min heap, add the first thing of each list, somehow keep track of where it came from, increment that things front ptr

    */
}