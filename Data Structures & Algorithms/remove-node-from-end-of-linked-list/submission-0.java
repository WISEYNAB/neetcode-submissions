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
        int m = 0;

        ListNode curr = head;

        while(curr != null){
            m++;
            curr = curr.next;
        }

        int pos = 0;
        ListNode prev = null;
        ListNode c = head;

        while(c != null){
            if(pos == m - n){
                if(pos == 0) return head.next;
                prev.next = c.next;
                return head;
            }

            prev = c;
            c = c.next;
            pos++;
        }
        return head;
    }
}
