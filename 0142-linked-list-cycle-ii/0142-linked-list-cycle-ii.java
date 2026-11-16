/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode fast=head, slow= head;
        while(fast!=null){
            if(fast.next==null){
                return null;
            }
            fast = fast.next.next;
            slow = slow.next;
        if(fast == slow){
            break;
        }
        } 
        ListNode curr =head;
        if(fast == slow){
            while(curr != slow){
                curr = curr.next;
                slow = slow.next;
            }
             return curr;
        }
        return null;
        }
}