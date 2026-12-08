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
        ListNode slow = head, fast = head;
        while(fast.next != null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode mid = slow.next;
        slow.next = null;

        ListNode head2 = reverse(mid);



        ListNode head1 = head;
        while(head2 != null){
            ListNode tmp1 = head1.next;
            ListNode tmp2 = head2.next;

            head1.next = head2;
            head2.next = tmp1;

            head1 = tmp1;
            head2= tmp2;
        }
    }

    ListNode reverse(ListNode node){
        if(node == null || node.next == null) return node;
        ListNode newHead = reverse(node.next);
        node.next.next = node;
        node.next = null;
        return newHead;
    }
}
