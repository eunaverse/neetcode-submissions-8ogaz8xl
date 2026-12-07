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
        ListNode pointer = new ListNode(0, head);
        ListNode fast = pointer;
        while(n > 0 && fast != null){
            fast = fast.next;
            n--;
        }
        if(fast == null) return null;
        ListNode slow = pointer;
        while(fast.next!=null){
            fast = fast.next;
            slow = slow.next;
        }

        slow.next = slow.next.next;
        return pointer.next;
    }
}
