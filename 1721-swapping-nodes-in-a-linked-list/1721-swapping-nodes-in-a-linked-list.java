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
    public ListNode swapNodes(ListNode head, int k) {
        ListNode c = head;
        ListNode e = head;

int co=1;
    while(c.next != null){
        c = c.next;
        co++;
    }
    c = head;
    int i=1;
    while(i < k){
        c = c.next;
        i++;
    }
    int j=1;
    while(j < co-k+1){
        e = e.next;
        j++;
    }
    int t = c.val;
    c.val= e.val;
    e.val= t;
return head;
}
}