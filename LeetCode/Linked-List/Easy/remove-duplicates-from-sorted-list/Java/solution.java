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
    public ListNode deleteDuplicates(ListNode head) {
        if(head == null) return null;
        ListNode curr = head;
        ListNode resH = curr;
        ListNode res = resH;

        while(curr.next != null) {
            if(curr.next.val != curr.val) {
                res.next = curr.next;
                res = res.next;
            }
            curr = curr.next;
        }
        res.next = null;
        return resH;
    }
}
