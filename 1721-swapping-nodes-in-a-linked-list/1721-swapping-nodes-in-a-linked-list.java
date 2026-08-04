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
        ListNode curr = head;
        ListNode end = head;

int count=1;
    while(curr.next != null){
        curr = curr.next;
        count++;
    }
    curr = head;
    int i=1;
    while(i < k){
        curr = curr.next;
        i++;
    }
    int j=1;
    while(j < count-k+1){
        end = end.next;
        j++;
    }
    int temp = curr.val;
    curr.val= end.val;
    end.val= temp;
return head;
}
}