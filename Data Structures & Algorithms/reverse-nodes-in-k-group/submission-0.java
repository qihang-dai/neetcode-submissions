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
    public ListNode reverseKGroup(ListNode head, int k) {
        if(head == null || k == 1) return head;
        ListNode dummy = new ListNode(0, head),  groupPrev = dummy;

        while(true){
            ListNode kth = groupPrev;
            for(int i = 0; i < k && kth != null; i++) {
                kth = kth.next;
            }

            if(kth == null) break;

            ListNode groupNext = kth.next;
            ListNode prev = groupNext;
            ListNode cur = groupPrev.next;

            while(cur !=  groupNext){
                ListNode next = cur.next;
                cur.next = prev;
                prev = cur;
                cur = next;
            }

            ListNode newGroupPrev = groupPrev.next;
            groupPrev.next = prev;
            groupPrev = newGroupPrev;
        }
        return dummy.next;

    }
}
