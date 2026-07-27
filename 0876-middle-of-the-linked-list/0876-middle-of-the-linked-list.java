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
    public ListNode middleNode(ListNode head) {
        ListNode curr = head;
        int count =0;
        if(head== null){
            return null;
        }
        while(curr!=null){
            count++;
            curr = curr.next;
        }
        double value = Math.ceil(count/2);
        curr = head;
        int i=0;
        while(i < value){
            curr = curr.next;
            i++;
        }
        return curr;
    }
}