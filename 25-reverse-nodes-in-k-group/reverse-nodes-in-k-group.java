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
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode groupPrev = dummy;

        while (true) {
            // 1. We find the k-th node from groupPrev.
            ListNode kth = groupPrev;
            for (int i = 0; i < k && kth != null; i++) {
                kth = kth.next;
            }
            // If the number of nodes is less than k, we don’t touch the remaining part.
            if (kth == null) {
                break;
            }

            // 2. We remember the start of the next group.
            ListNode groupNext = kth.next;

            // 3. We flip a group of k nodes.
            ListNode prev = groupNext;
            ListNode curr = groupPrev.next;
            while (curr != groupNext) {
                ListNode temp = curr.next;
                curr.next = prev;
                prev = curr;
                curr = temp;
            }

            // 4. We connect the inverted group with the previous part.
            ListNode temp = groupPrev.next; // the old first node of the group
            groupPrev.next = kth;           // kth becomes the new first
            groupPrev = temp;               // we shift groupPrev to the end of the group.
        }

        return dummy.next;
    }
}