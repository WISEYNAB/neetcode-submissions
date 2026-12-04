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
        List<Integer> ref = new ArrayList<>();
        ListNode trav = head;

        while(trav != null){
            ref.add(trav.val);
            trav = trav.next;
        }

        int n = ref.size();

        int i = 1;
        int j = n-1;

        ListNode curr = head;

        while(i <= j){
            ListNode nj = new ListNode(ref.get(j));
            curr.next = nj;
            curr = curr.next;
            j--;
            if(i <= j){
                ListNode ni = new ListNode(ref.get(i));
                curr.next = ni;
                curr = curr.next;
                i++;
            } 
        }
        curr.next = null;
        
    }
}
