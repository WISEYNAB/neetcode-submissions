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
        ListNode head = null;

        int n = lists.length;

        for(int i = 0;i < n;i++){
            head = merge(head,lists[i]);
        }

        return head;
    }

    ListNode merge(ListNode head1,ListNode head2){
        ListNode head = null;
        ListNode curr = null;
        if(head1 == null) return head2;
        if(head2 == null) return head1;
        if(head1.val >= head2.val){
            head = head2;
            head2 = head2.next;
        } else {
            head = head1;
            head1 = head1.next;
        }

        curr = head;
        while(head1 != null && head2 != null){
            if(head1.val <= head2.val){
                curr.next = head1;
                head1 = head1.next;
                curr = curr.next;
            } else {
                curr.next = head2;
                head2 = head2.next;
                curr = curr.next;
            }
        }

        if(head1 != null){
            curr.next = head1;
        }

        if(head2 != null){
            curr.next = head2;
        }

        return head;
    }
}
