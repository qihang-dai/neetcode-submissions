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
        ListNode dummy = new ListNode();
        ListNode cur = dummy;
        int carry = 0;
        while(l1 != null && l2 != null){
            int total = l1.val + l2.val + carry;
            int val = total % 10;
            carry = total /10;
            cur.next = new ListNode(val);
            cur = cur.next;
            l1 = l1.next;
            l2 = l2.next;
        }

        ListNode l = l1 != null ? l1 : l2;
        while(l != null){
            int total = l.val + carry;
            int val = total%10;
            carry = total/10;

            cur.next = new ListNode(val);
            cur = cur.next;
            l = l.next;
        }

        if(carry != 0) cur.next = new ListNode(carry);
        return dummy.next;
    }
}
