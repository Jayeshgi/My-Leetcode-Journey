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
    public boolean isPalindrome(ListNode head) {
        if(head == null){
            return true;
        }
        ListNode curr = head;
        int count =0;
       
        while(curr != null){
            count++;
            curr = curr.next;
        }
        curr = head;
         int arr[] = new int[count];
         int i =0;
         while(head != null){
            arr[i]= head.val;
            head = head.next;
            i++;
         }
         boolean palindrome =true;
         int right = count -1;
         for(int left = 0; left < count/2; left++){
            if(arr[left] == arr[right]){
                right--;
            }else{
                palindrome = false;
                break;
            }
         }
        return palindrome;
    }
}