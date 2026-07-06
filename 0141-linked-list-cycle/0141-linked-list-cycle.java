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
    public boolean hasCycle(ListNode head) {
        if(head == null){
            return false;
        }
         ListNode Slow= head;
        ListNode Fast= head.next;
        while(Slow != Fast ){
            if(Fast == null || Fast.next == null){
                return false;
            }
            Slow = Slow.next;
            Fast = Fast.next.next;
        }

        return true;
    }
}