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
        ListNode pre = null;
        ListNode temp = head;
        boolean first = true;
        while (temp != null) {
            int size = 0;
            ListNode prehead = temp;

            while (temp != null && size < k) {
                temp = temp.next;
                size++;
            }
            ListNode tail = temp;
            ListNode next = null ;
            
            if(temp!= null){
                next = temp.next;
            }

            if (size == k) {
                ListNode newhead = reverse(prehead, size);
                if (pre != null) {
                    pre.next = newhead;
                }
                ListNode newtail = prehead;
                newtail.next = tail;

                pre = newtail;

                if (first) {
                    head = newhead;
                    first = false;
                }
            }
        }

        return head;
    }

    ListNode reverse(ListNode head, int size) {
        ListNode pre = null;
        ListNode curr = head;

        while (curr != null && size-- > 0) {
            ListNode front = curr.next;
            curr.next = pre;
            pre = curr;
            curr = front;
        }

        return pre;
    }

}
