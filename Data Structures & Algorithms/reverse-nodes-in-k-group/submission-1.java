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
        ListNode dummy = new ListNode(0, head);
        ListNode prevLast = dummy;
        ListNode cur = head;

        while(cur!=null){
            ListNode end = cur;
            for(int i=1;i<k && end!=null;i++){
                end = end.next;
            }

            if(end==null) break;

            ListNode next = end.next;
            end.next = null;
            prevLast.next = reverse(cur);
            prevLast = cur;

            cur.next = next;
            cur = next;
        }

        return dummy.next;
    }

    private ListNode reverse(ListNode list){
        ListNode prev = null;

        while(list!=null){
            ListNode next = list.next;
            list.next = prev;
            prev = list;
            list =next;
        }

        return prev;
    }
}