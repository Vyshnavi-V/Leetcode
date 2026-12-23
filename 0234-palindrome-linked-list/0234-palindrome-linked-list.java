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
        // Fast & Slow + Reversal Pattern
         // Step 1: Find the middle using slow and fast pointers
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        // Step 2: Reverse the second half of the linked list
        ListNode prev=null;
        ListNode current=slow;
        while(current!=null){
            ListNode nxt=current.next; // Store the next node
            current.next=prev; // Reverse the current link
            prev=current;  // Move prev one step forward
            current=nxt; // Move current one step forward
        }
        // Step 3: Compare the first half with the reversed second half
        while(prev!=null){
            if(head.val!=prev.val){ // Values don't match, so not a palindrome
                return false;
            }
            head=head.next; // Move head forward
            prev=prev.next; // Move prev forward
        }
    return true;
    }
}

/*
TIME COMPLEXITY: O(n)
- Find the middle, reverse the second half and compare values.

SPACE COMPLEXITY: O(1)
- Only pointer variables are used.
*/